package negocio;

import java.util.List;
import java.util.Map;

import entidades.Curso;

public interface CursoNegocio {
	List<Curso> cursosDocente(int docenteId) throws Exception;
	 List<Curso> listarCursos() throws Exception;
	 List<Map<String,String>> listarMaterias() throws Exception;
	 List<Map<String,String>> listarDocentes() throws Exception;
	 void validarCurso(String descripcion,int materia,int docente,int anio,int semestre,int capacidad) throws Exception;
 void agregar(String descripcion,int materia,int docente,int anio,int semestre,int capacidad) throws Exception;
}
