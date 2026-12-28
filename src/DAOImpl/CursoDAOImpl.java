package DAOImpl;

import entidades.Curso;
import java.sql.*;
import java.util.*;
import DAO.CursoDAO;


public class CursoDAOImpl implements CursoDAO {
	private static final String ANIO_COL = "A" + (char) 0x00F1 + "o";   
    private static final String SELECT =
        "SELECT c.*, m.Descripcion_Materia, CONCAT(d.Nombre, ' ', d.Apellido) AS docenteNombre " +
        "FROM cursos c JOIN materias m ON m.idMateria=c.idMateria " +
        "JOIN docentes d ON d.idDocente=c.idDocente";    
    
    public List<Curso> cursosDocente(int docenteId) throws Exception {   
        List<Curso> cursos = new ArrayList<Curso>();        
        String sql = SELECT + " WHERE c.activo=1 AND c.idDocente=? ORDER BY c.idCurso DESC";        
        try (Connection c = Conexion.abrir(); PreparedStatement p = c.prepareStatement(sql)) {    	
            p.setInt(1, docenteId);            
            try (ResultSet r = p.executeQuery()) {     	            
                while (r.next()) cursos.add(map(r));               
            }
        }
        return cursos;       
    }

    public List<Curso> listarCursos() throws Exception {
        List<Curso> cursos = new ArrayList<Curso>();        
        String sql = SELECT + " WHERE c.activo=1 ORDER BY c.idCurso DESC";        
        try (Connection c = Conexion.abrir(); PreparedStatement p = c.prepareStatement(sql); ResultSet r = p.executeQuery()) {    	
            while (r.next()) cursos.add(map(r));           
        }
        return cursos;        
    }

  
    @Override
    public List<Map<String, String>> listarMaterias() throws Exception {
        List<Map<String, String>> materias = new ArrayList<Map<String, String>>();
        String sql = "SELECT idMateria,Descripcion_Materia FROM materias ORDER BY Descripcion_Materia";
        try (Connection c = Conexion.abrir(); Statement s = c.createStatement(); ResultSet r = s.executeQuery(sql)) {
            while (r.next()) {
                Map<String, String> m = new HashMap<String, String>();               
                m.put("id", r.getString("idMateria"));               
                m.put("nombre", r.getString("Descripcion_Materia"));
                materias.add(m);                
            }
        }
        return materias;        
    }

   
    @Override
    public List<Map<String, String>> listarDocentes() throws Exception {
        List<Map<String, String>> docentes = new ArrayList<Map<String, String>>();
        String sql = "SELECT d.idDocente,CONCAT(d.Nombre,' ',d.Apellido) AS nombre " +
            "FROM docentes d JOIN usuarios u ON u.idDocente_Usuario=d.idDocente " +
            "WHERE d.activo=1 ORDER BY d.Apellido";       
        try (Connection c = Conexion.abrir(); Statement s = c.createStatement(); ResultSet r = s.executeQuery(sql)) {    	
            while (r.next()) {
                Map<String, String> d = new HashMap<String, String>();               
                d.put("id", r.getString("idDocente"));                
                d.put("nombre", r.getString("nombre"));
                docentes.add(d);               
            }
        }
        return docentes;        
    }

    private Curso map(ResultSet r) throws Exception {   
        int anio = r.getInt(5);        
        return new Curso(r.getInt("idCurso"), r.getString("Descripcion_curso"),
            r.getString("Descripcion_Materia"), anio, r.getInt("Semestre"),
            r.getInt("capacidad"), r.getInt("idDocente"), r.getString("docenteNombre"));       
    }

    public void agregar(String descripcion, int materia, int docente, int anio, int semestre, int capacidad) throws Exception {        
        String sql = "INSERT INTO cursos(idMateria, Descripcion_curso, Semestre, `" + ANIO_COL + "`, idDocente, capacidad, activo) VALUES(?,?,?,?,?,?,1)";
        try (Connection c = Conexion.abrir(); PreparedStatement p = c.prepareStatement(sql)) {    	
            p.setInt(1, materia);            
            p.setString(2, descripcion);
            p.setInt(3, semestre);
            p.setInt(4, anio);
            p.setInt(5, docente);
            p.setInt(6, capacidad);
            p.executeUpdate();            
        }
    }
}
