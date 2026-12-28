package DAO;

import entidades.Calificacion;
import java.util.List;
import java.util.Map;

/** Operaciones de persistencia para las calificaciones de los alumnos. */
public interface NotaDAO {
    boolean docenteTieneCurso(int cursoId, int docenteId) throws Exception;
    List<Map<String, Object>> listarAlumnos(int cursoId) throws Exception;
    void guardarNotas(int cursoId, int docenteId, List<Calificacion> calificaciones) throws Exception;
}
