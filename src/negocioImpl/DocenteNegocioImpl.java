package negocioImpl;
import DAO.DocenteDAO;
import DAOImpl.DocenteDAOImpl;
import entidades.Docente;
import entidades.OpcionCatalogo;
import negocio.DocenteNegocio;
import java.util.List;

public class DocenteNegocioImpl implements DocenteNegocio {
		 private DocenteDAO dao=new DocenteDAOImpl();		
		 public List<Docente> listar(String f,int p,int t)throws Exception{		
			 if(p<1||t<1||t>500)throw new IllegalArgumentException("Paginación de docentes inválida.");			 
			 return dao.listar(f,p,t);			
		}
		 public int contar(String f)throws Exception{		
			 return dao.contar(f);			
		}
		 
		 public Docente buscarDocente(int id)throws Exception{		
			 if(id<=0)			
				 throw new IllegalArgumentException("Identificador de docente inválido.");			 	
			 return dao.buscarDocente(id);			 
		}
		 
		 public void validar(Docente d)throws Exception{
		  if(d==null||d.getLegajo()<=0||d.getDni()<=0||vacio(d.getNombre())||vacio(d.getApellido())||vacio(d.getEmail())
		    ||d.getPaisId()<=0||d.getProvinciaId()<=0||d.getLocalidadId()<=0||d.getCarreraId()<=0)
		   throw new Exception("Complete los campos obligatorios con valores válidos.");		 
		  if(d.getNombre().trim().length()>45||d.getApellido().trim().length()>45||d.getEmail().trim().length()>45 ||(d.getDireccion()!=null&&d.getDireccion().length()>45))throw new IllegalArgumentException("Nombre, apellido, dirección y email admiten hasta 45 caracteres.");	  
		  if(d.getEmail().indexOf('@')<1||d.getEmail().lastIndexOf('.')<d.getEmail().indexOf('@')+2)throw new IllegalArgumentException("Ingrese un correo electrónico válido.");
		  if(d.getFechaNac()!=null&&!d.getFechaNac().trim().isEmpty())		
			  try{
				  java.sql.Date.valueOf(d.getFechaNac());				 
			  }catch(IllegalArgumentException ex){
				  throw new IllegalArgumentException("La fecha de nacimiento no es válida.");
			  }
		 }
		 
		 private boolean vacio(String s){		
			 return s==null||s.trim().isEmpty();			
		}
		 
		 public int crear(Docente d,String clave)throws Exception{		
			  validar(d);			  
			  if(dao.existeDni(d.getDni(),0))throw new IllegalArgumentException("Ya existe una persona activa con ese DNI.");			  
			  if(vacio(clave))throw new Exception("La contraseña inicial es obligatoria.");			 
			  if(clave.length()>45)throw new Exception("La contraseña admite hasta 45 caracteres según el esquema actual.");			 
			  return dao.crear(d,clave);			 
		 }
		 
		 public void modificar(Docente d,String clave)throws Exception{
			  validar(d); 			 
			  if(d.getId()<=0)throw new IllegalArgumentException("Identificador de docente inválido.");			 
			  if(dao.existeDni(d.getDni(),d.getId()))throw new IllegalArgumentException("Ya existe otra persona activa con ese DNI.");			  
			  if(clave!=null&&clave.length()>45)throw new Exception("La contraseña admite hasta 45 caracteres según el esquema actual.");
			  dao.modificar(d,clave);			  
		 }
		 
		 public void darDeBaja(int id)throws Exception{
			 if(id<=0)throw new Exception("Identificador inválido.");dao.darDeBaja(id);			 
		}
		 public List<OpcionCatalogo> listarPaises()throws Exception{
			 return dao.listarPaises();			 
		}
		 public List<OpcionCatalogo> listarProvincias()throws Exception{
			 return dao.listarProvincias();
		}
		 public List<OpcionCatalogo> listarLocalidades()throws Exception{
			 return dao.listarLocalidades();
		}
}
