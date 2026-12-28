package negocio;
import entidades.Docente;
import entidades.OpcionCatalogo;
import java.util.List;
public interface DocenteNegocio {
 List<Docente> listar(String filtro,int pagina,int tamanio)throws Exception;
 int contar(String filtro)throws Exception;
 Docente buscarDocente(int id)throws Exception;
 void validar(Docente d) throws Exception;
 int crear(Docente d,String clave)throws Exception;
 void modificar(Docente d,String nuevaClave)throws Exception;
 void darDeBaja(int id)throws Exception;
 List<OpcionCatalogo> listarPaises()throws Exception;
 List<OpcionCatalogo> listarProvincias()throws Exception;
 List<OpcionCatalogo> listarLocalidades()throws Exception;
}
