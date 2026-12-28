package negocio;
import java.util.List;
import entidades.Alumno;
import entidades.OpcionCatalogo;



public interface AlumnoNegocio {
 List<Alumno> listar(String filtro,int limite,int offset) throws Exception;
 int contar(String filtro) throws Exception;
 Alumno buscarAlumno(int id) throws Exception;
 void validar(Alumno alumno) throws Exception;
 void crear(Alumno alumno) throws Exception;
 void modificar(Alumno alumno) throws Exception;
 boolean bajaLogica(int id) throws Exception;
 List<OpcionCatalogo> listarPaises() throws Exception;
 List<OpcionCatalogo> listarProvincias() throws Exception;
 List<OpcionCatalogo> listarLocalidades() throws Exception;
}
