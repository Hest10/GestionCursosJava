package DAO;
import entidades.Usuario;
public interface UsuarioDAO { Usuario autenticarDocente(int id, String clave) throws Exception; }
