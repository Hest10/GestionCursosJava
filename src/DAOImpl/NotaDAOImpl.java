package DAOImpl;

import DAO.NotaDAO;
import entidades.Calificacion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class NotaDAOImpl implements NotaDAO {
    @Override
    public boolean docenteTieneCurso(int cursoId, int docenteId) throws Exception {
        String sql = "SELECT idCurso FROM cursos WHERE idCurso=? AND idDocente=? AND activo=1";        
        try (Connection c = Conexion.abrir(); PreparedStatement p = c.prepareStatement(sql)) {    	 
            p.setInt(1, cursoId);           
            p.setInt(2, docenteId);
            try (ResultSet r = p.executeQuery()) {           
                return r.next();                
            }
        }
    }

    @Override
    public List<Map<String, Object>> listarAlumnos(int curso) throws Exception {   
        String sql = "SELECT ax.idAlumnosxcurso,a.Legajo,a.Nombre,a.Apellido,ax.parcial1,ax.parcial2," +
            "ax.recuperatorio1,ax.recuperatorio2,ax.estado FROM alumnosxcurso ax JOIN alumnos a ON a.idAlumno=ax.idAlumno " +
            "WHERE ax.idCurso=? AND ax.activo=1 AND a.activo=1 ORDER BY a.Apellido,a.Nombre";       
        List<Map<String, Object>> listAlumnis = new ArrayList<Map<String, Object>>();       
        try (Connection c = Conexion.abrir(); PreparedStatement p = c.prepareStatement(sql)) {    	
            p.setInt(1, curso);            
            try (ResultSet r = p.executeQuery()) {           
                while (r.next()) {                
                    Map<String, Object> unAlumni = new HashMap<String, Object>();                   
                    for (String campo : new String[]{"idAlumnosxcurso", "Legajo", "Nombre", "Apellido", "parcial1", "parcial2", "recuperatorio1", "recuperatorio2", "estado"})
                    	unAlumni.put(campo, r.getObject(campo));                    	
                    listAlumnis.add(unAlumni);                    
                }
            }
        }
        return listAlumnis;        
    }

    @Override
    public void guardarNotas(int cursoId, int docenteId, List<Calificacion> calificaciones) throws Exception {   
        String sql = "UPDATE alumnosxcurso SET parcial1=?,parcial2=?,recuperatorio1=?,recuperatorio2=?,estado=? " +
                     "WHERE idAlumnosxcurso=? AND idCurso=? AND activo=1";        
        try (Connection c = Conexion.abrir()) {        
            c.setAutoCommit(false);           
            try {                
                try (PreparedStatement p = c.prepareStatement(
                        "SELECT idCurso FROM cursos WHERE idCurso=? AND idDocente=? AND activo=1 FOR UPDATE")) {                
                    p.setInt(1, cursoId);                    
                    p.setInt(2, docenteId);
                    try (ResultSet r = p.executeQuery()) {                   
                        if (!r.next()) throw new IllegalArgumentException("El curso no existe, está inactivo o no pertenece al docente.");                       
                    }
                }
                try (PreparedStatement update = c.prepareStatement(sql)) {                	
                    if (calificaciones != null) {                   	
                        for (Calificacion calificacion : calificaciones) {                        
                            update.setObject(1, calificacion.getParcial1());
                            update.setObject(2, calificacion.getParcial2());
                            update.setObject(3, calificacion.getRecuperatorio1());
                            update.setObject(4, calificacion.getRecuperatorio2());
                            update.setString(5, calificacion.getEstado());
                            update.setInt(6, calificacion.getIdInscripcion());
                            update.setInt(7, cursoId);
                            update.addBatch();                            
                        }
                    }
                    update.executeBatch();                   
                }
                c.commit();               
            } catch (Exception e) {
                try { c.rollback(); } catch (Exception rollback) { e.addSuppressed(rollback); }                
                throw e;               
            } finally {            
                try { c.setAutoCommit(true); } catch (Exception ignored) { }                
            }
        }
    }
}
