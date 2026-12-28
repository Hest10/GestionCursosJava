package negocioImpl;

import DAO.CursoAlumnoDAO;
import DAOImpl.CursoAlumnoDAOImpl;
import negocio.CursoAlumnoNegocio;
import java.util.List;
import java.util.Map;


public class CursoAlumnoNegocioImpl implements CursoAlumnoNegocio {
    private final CursoAlumnoDAO dao = new CursoAlumnoDAOImpl();
    @Override public Map<String, Object> obtenerCurso(int id) throws Exception { 
    	if(id<1)throw new IllegalArgumentException("Curso inválido."); 
    	return dao.obtenerCurso(id); 
    }
    
    @Override public List<Map<String, Object>> listarAlumnos(int id) throws Exception { 
    	if(id<1)throw new IllegalArgumentException("Curso inválido."); 
    	return dao.listarAlumnos(id); 
    }
    
    @Override public void validarInscripcion(int cursoId, int capacidad, int[] alumnos) throws Exception {    
        if (cursoId < 1) throw new IllegalArgumentException("Curso inválido.");
        if (capacidad < 1) throw new IllegalArgumentException("La capacidad del curso no es válida.");
        if (alumnos == null) return;       
        if (alumnos.length > capacidad) throw new IllegalArgumentException("La cantidad de alumnos supera la capacidad del curso.");        
        java.util.Set<Integer> ids = new java.util.HashSet<Integer>();        
        for (int id : alumnos) {       
            if (id < 1) throw new IllegalArgumentException("Hay un identificador de alumno inválido.");           
            if (!ids.add(id)) throw new IllegalArgumentException("No se puede inscribir dos veces al mismo alumno.");            
        }
    }
    @Override public void guardarInscripcion(int cursoId, int capacidad, int[] alumnos) throws Exception {    	
        validarInscripcion(cursoId, capacidad, alumnos);        
        dao.guardarInscripcion(cursoId, capacidad, alumnos);       
    }
}
