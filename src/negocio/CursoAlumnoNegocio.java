package negocio;

import java.util.List;
import java.util.Map;

/** Reglas de negocio para asignar alumnos a cursos. */
public interface CursoAlumnoNegocio {
    Map<String, Object> obtenerCurso(int cursoId) throws Exception;
    List<Map<String, Object>> listarAlumnos(int cursoId) throws Exception;
    void validarInscripcion(int cursoId, int capacidad, int[] alumnosSeleccionados) throws Exception;
    void guardarInscripcion(int cursoId, int capacidad, int[] alumnosSeleccionados) throws Exception;
}
