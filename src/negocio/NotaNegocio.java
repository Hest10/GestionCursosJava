package negocio;

import java.util.List;
import java.util.Map;


/** Reglas de negocio para consultar y guardar las notas de un curso. */
public interface NotaNegocio {
    boolean docenteTieneCurso(int cursoId, int docenteId) throws Exception;
    List<Map<String, Object>> listarAlumnos(int cursoId) throws Exception;
    void guardarNotas(int cursoId, int docenteId, String[] ids, Map<String, String> valores) throws Exception;
}
