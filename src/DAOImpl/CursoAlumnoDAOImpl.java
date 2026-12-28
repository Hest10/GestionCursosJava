package DAOImpl;

import DAO.CursoAlumnoDAO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;


public class CursoAlumnoDAOImpl implements CursoAlumnoDAO {
    @Override
    public Map<String, Object> obtenerCurso(int id) throws Exception {
        String sql = "SELECT c.idCurso,c.Descripcion_curso,c.capacidad,m.Descripcion_Materia," +
            "CONCAT(d.Nombre,' ',d.Apellido) AS docenteNombre " +
            "FROM cursos c JOIN materias m ON m.idMateria=c.idMateria " +
            "JOIN docentes d ON d.idDocente=c.idDocente WHERE c.idCurso=? AND c.activo=1";       
        try (Connection c = Conexion.abrir(); PreparedStatement p = c.prepareStatement(sql)) {    	
            p.setInt(1, id);            
            try (ResultSet r = p.executeQuery()) {            
                if (!r.next()) return null;                
                Map<String, Object> listaCursos = new HashMap<String, Object>();               
                listaCursos.put("id", r.getInt("idCurso"));               
                listaCursos.put("descripcion", r.getString("Descripcion_curso"));
                listaCursos.put("capacidad", r.getInt("capacidad"));
                listaCursos.put("materia", r.getString("Descripcion_Materia"));
                listaCursos.put("docente", r.getString("docenteNombre"));
                return listaCursos;                
            }
        }
    }

    @Override
    public List<Map<String, Object>> listarAlumnos(int cursoId) throws Exception {	
    	String sql = "SELECT a.idAlumno, a.Legajo, a.Dni, a.Nombre, a.Apellido, " +
    		    "EXISTS (SELECT 1 FROM alumnosxcurso ax " +
    		    "WHERE ax.idAlumno = a.idAlumno AND ax.idCurso = ? AND ax.activo = 1) AS inscrito " +
    		    "FROM alumnos a " +
    		    "WHERE a.activo = 1 " +
    		    "ORDER BY a.Apellido, a.Nombre";    	
        List<Map<String, Object>> listaAlumni = new ArrayList<Map<String, Object>>();        
        try (Connection c = Conexion.abrir(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setInt(1, cursoId);
            try (ResultSet r = p.executeQuery()) {
                while (r.next()) {
                    Map<String, Object> unAlumni = new HashMap<String, Object>();
                    unAlumni.put("id", r.getInt("idAlumno"));
                    unAlumni.put("legajo", r.getObject("Legajo"));
                    unAlumni.put("dni", r.getObject("Dni"));
                    unAlumni.put("nombre", r.getString("Nombre"));
                    unAlumni.put("apellido", r.getString("Apellido"));
                    unAlumni.put("inscrito", r.getInt("inscrito") == 1);                    
                    listaAlumni.add(unAlumni);                   
                }
            }
        }
        return listaAlumni;        
    }

    @Override
    public void guardarInscripcion(int cursoId, int capacidad, int[] seleccionados) throws Exception {   
        Set<Integer> ids = new HashSet<Integer>();        
        if (seleccionados != null) 
        	for (int id : seleccionados) if (id > 0) ids.add(id);        
        if (ids.size() > capacidad) throw new IllegalArgumentException("La cantidad seleccionada supera la capacidad del curso (" + capacidad + ").");
        try (Connection c = Conexion.abrir()) {       
            c.setAutoCommit(false);           
            try {
                try (PreparedStatement psalum = c.prepareStatement(
                        "SELECT idCurso FROM cursos WHERE idCurso=? AND activo=1 FOR UPDATE")) {                	
                    psalum.setInt(1, cursoId);
                    try (ResultSet r = psalum.executeQuery()) {
                        if (!r.next()) throw new IllegalArgumentException("El curso no existe o está inactivo.");
                    }
                }
                try (PreparedStatement psalumni = c.prepareStatement("SELECT idAlumno FROM alumnos WHERE idAlumno=? AND activo=1");
                     PreparedStatement buscar = c.prepareStatement("SELECT idAlumnosxcurso FROM alumnosxcurso WHERE idCurso=? AND idAlumno=? ORDER BY idAlumnosxcurso DESC LIMIT 1");
                     PreparedStatement reactivar = c.prepareStatement("UPDATE alumnosxcurso SET activo=1 WHERE idAlumnosxcurso=?");
                     PreparedStatement insertar = c.prepareStatement("INSERT INTO alumnosxcurso(idCurso,idAlumno,activo,estado) VALUES(?,?,1,NULL)");
                     PreparedStatement desactivar = c.prepareStatement("UPDATE alumnosxcurso SET activo=0 WHERE idCurso=? AND idAlumno=? AND activo=1")) {
                    for (int id : ids) {                    
                        psalumni.setInt(1, id);                       
                        try (ResultSet r = psalumni.executeQuery()) {                       
                            if (!r.next()) throw new IllegalArgumentException("Uno de los alumnos seleccionados no existe o está inactivo.");                            
                        }
                        buscar.setInt(1, cursoId); buscar.setInt(2, id);                       
                        try (ResultSet r = buscar.executeQuery()) {                        
                            if (r.next()) { reactivar.setInt(1, r.getInt(1)); reactivar.executeUpdate(); }                            
                            else { insertar.setInt(1, cursoId); insertar.setInt(2, id); insertar.executeUpdate(); }                            
                        }
                    }
                                        
                    
                    try (PreparedStatement actuales = c.prepareStatement(
                            "SELECT DISTINCT idAlumno FROM alumnosxcurso WHERE idCurso=? AND activo=1")) {                    
                        actuales.setInt(1, cursoId);                        
                        try (ResultSet r = actuales.executeQuery()) {                        
                            List<Integer> quitar = new ArrayList<Integer>();                           
                            while (r.next())                             
                            	if (!ids.contains(r.getInt(1)))                             	
                            		quitar.add(r.getInt(1));                            		
                            
                            for (int id : quitar) {                             
                            	desactivar.setInt(1, cursoId); 
                            	desactivar.setInt(2, id);                             	
                            	desactivar.executeUpdate();                             	
                            }
                        }
                    }
                }
                c.commit();               
            } catch (Exception e) {
                c.rollback();                
                throw e;               
            } finally { c.setAutoCommit(true); }           
        }
    }
}
