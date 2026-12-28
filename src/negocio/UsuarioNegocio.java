package negocio;

import entidades.Usuario;

public interface UsuarioNegocio {
	Usuario autenticarDocente(int id, String clave) throws Exception;
}
