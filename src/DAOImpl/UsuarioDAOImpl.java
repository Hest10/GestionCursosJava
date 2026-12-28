package DAOImpl;
import DAOImpl.Conexion;
import entidades.Usuario;
import java.sql.*;

import DAO.UsuarioDAO;
public class UsuarioDAOImpl implements UsuarioDAO {
	 public Usuario autenticarDocente(int id,String clave)throws Exception{	
	  String sql="SELECT u.idusuarios,d.idDocente,CONCAT(d.Nombre,' ',d.Apellido) nombre FROM usuarios u JOIN docentes d ON d.idDocente=u.idDocente_Usuario WHERE u.idusuarios=? AND u.contrasenia=? AND d.activo=1";
		  try(Connection c=Conexion.abrir();PreparedStatement p=c.prepareStatement(sql)){		  
			   p.setInt(1,id);
			   p.setString(2,clave);			   
			   try(ResultSet r=p.executeQuery()){				
				   if(r.next())
					   return new Usuario(r.getInt("idusuarios"),r.getInt("idDocente"),r.getString("nombre"),"DOCENTE");				   
			   }
		  }return null;
	 }
}
