package negocioImpl;
import DAO.*;
import DAOImpl.*;
import entidades.Usuario;

public class AutenticacionNegocioImpl{
	 private UsuarioDAO dao=new UsuarioDAOImpl();	 
	 
	 public Usuario loginDocente(int id,String clave)throws Exception{	 
		 if(id<=0||clave==null||clave.trim().isEmpty()||clave.length()>256)throw new IllegalArgumentException("Ingrese un identificador y una contraseña válidos.");
		 	return dao.autenticarDocente(id,clave);		 	
	}
	 
	 public boolean loginAdmin(String usuario,String clave){	
		 if(usuario==null||clave==null||usuario.trim().isEmpty()||clave.trim().isEmpty()||usuario.length()>100||clave.length()>256)		
			 return false;		 	
	  String u=System.getenv("APP_ADMIN_USER");	  
	  String p=System.getenv("APP_ADMIN_PASS");	  	  
	  
if(u==null)u="admin";
if(p==null)p="admin123";

	  return u.equals(usuario)&&p.equals(clave);	 
	 }
}
