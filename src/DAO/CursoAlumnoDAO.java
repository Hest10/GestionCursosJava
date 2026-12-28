package DAO;

import java.util.List;
import java.util.Map;

/** Persistencia de la inscripción de alumnos a cursos. */
public interface CursoAlumnoDAO {
    Map<String, Object> obtenerCurso(int cursoId) throws Exception;
    List<Map<String, Object>> listarAlumnos(int cursoId) throws Exception;
    void guardarInscripcion(int cursoId, int capacidad, int[] alumnosSeleccionados) throws Exception;
}
