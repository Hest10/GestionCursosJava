package negocioImpl;
import DAO.AlumnoDAO;
import DAOImpl.AlumnoDAOImpl;
import entidades.Alumno;
import entidades.OpcionCatalogo;
import negocio.AlumnoNegocio;
import java.util.List;

public class AlumnoNegocioImpl implements AlumnoNegocio {
	 private AlumnoDAO dao=new AlumnoDAOImpl();
	 
	 public List<Alumno> listar(String filtro,int limite,int offset)throws Exception{
		 if(limite<1||limite>500||offset<0)
			 throw new IllegalArgumentException("Paginación de alumnos inválida.");
		 return dao.listar(filtro,limite,offset);
	}
	 public int contar(String filtro)throws Exception{return dao.contar(filtro);}
	 
	 public Alumno buscarAlumno(int id)throws Exception{
		 if(id<=0)
			 throw new IllegalArgumentException("Identificador de alumno inválido.");
		 return dao.buscarAlumno(id);
	}
	 
	 public void validar(Alumno a)throws Exception{
		  if(a==null||a.getLegajo()<=0||a.getDni()<=0||vacio(a.getNombre())||vacio(a.getApellido())||vacio(a.getEmail())||a.getPaisId()<=0||a.getProvinciaId()<=0||a.getLocalidadId()<=0||a.getCarreraId()<=0)throw new Exception("Complete los campos obligatorios con valores válidos.");
		  if(a.getNombre().trim().length()>45||a.getApellido().trim().length()>45||a.getEmail().trim().length()>45||(a.getDireccion()!=null&&a.getDireccion().length()>45))throw new Exception("Nombre, apellido, dirección y email admiten hasta 45 caracteres.");
		  if(a.getEmail()==null||a.getEmail().indexOf('@')<1||a.getEmail().lastIndexOf('.')<a.getEmail().indexOf('@')+2)throw new Exception("Ingrese un correo electrónico válido.");
		  if(a.getTelefono()!=null&&!a.getTelefono().trim().isEmpty()){
			  try{
				  long n=Long.parseLong(a.getTelefono());if(n<0||n>2147483647L)throw new NumberFormatException();
			  }catch(NumberFormatException e){
				  throw new Exception("El teléfono debe contener solo números y ser compatible con la base de datos actual.");
			  }
		  }
		  if(a.getFechaNac()!=null&&!a.getFechaNac().trim().isEmpty())try{
			  java.sql.Date.valueOf(a.getFechaNac());
		}catch(IllegalArgumentException e){
			throw new Exception("La fecha de nacimiento no es válida.");
		}
	}
	 private boolean vacio(String s){
		 return s==null||s.trim().isEmpty();
	}
	 public void crear(Alumno a)throws Exception{
		  validar(a);
		  if(dao.existeDni(a.getDni(),0))throw new IllegalArgumentException("Ya existe una persona activa con ese DNI.");
		  dao.crear(a);
	 }
	 public void modificar(Alumno a)throws Exception{
		  validar(a);
		  if(a.getId()<=0)throw new IllegalArgumentException("Identificador de alumno inválido.");
		  if(dao.existeDni(a.getDni(),a.getId()))throw new IllegalArgumentException("Ya existe otra persona activa con ese DNI.");
		  dao.modificar(a);
	 }
	 public List<OpcionCatalogo> listarPaises() throws Exception{return dao.listarPaises();}
	 public List<OpcionCatalogo> listarProvincias() throws Exception{return dao.listarProvincias();}
	 public List<OpcionCatalogo> listarLocalidades() throws Exception{return dao.listarLocalidades();}
	 public boolean bajaLogica(int id)throws Exception{
		 if(id<=0)throw new Exception("Identificador de alumno inválido.");
		 return dao.bajaLogica(id);
	}
}
