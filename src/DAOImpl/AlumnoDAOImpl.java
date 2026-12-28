package DAOImpl;

import DAO.AlumnoDAO;
import entidades.Alumno;
import entidades.OpcionCatalogo;
import java.sql.*;
import java.util.*;

public class AlumnoDAOImpl implements AlumnoDAO {
	 private static final String SELECT="SELECT a.idAlumno,a.Legajo,a.Dni,a.Nombre,a.Apellido,a.FechaNac,a.Direccion,a.idPais,a.idProvincia,a.idLocalidad,a.Email,a.Telefono,a.idCarrera,a.activo,pa.descripcion AS paisDescripcion,pr.descripcion AS provinciaDescripcion,lo.descripcion AS localidadDescripcion FROM alumnos a LEFT JOIN paises pa ON pa.idPais=a.idPais LEFT JOIN provincias pr ON pr.idProvincia=a.idProvincia LEFT JOIN localidades lo ON lo.idLocalidad=a.idLocalidad";
	 private Alumno map(ResultSet r)throws SQLException{	
		  Alumno a=new Alumno(); 
		  a.setId(r.getInt("idAlumno"));		  
		  a.setPaisDescripcion(r.getString("paisDescripcion"));
		  a.setProvinciaDescripcion(r.getString("provinciaDescripcion"));
		  a.setLocalidadDescripcion(r.getString("localidadDescripcion"));
		  a.setLegajo(r.getInt("Legajo"));a.setDni(r.getInt("Dni"));
		  a.setNombre(r.getString("Nombre"));
		  a.setApellido(r.getString("Apellido"));
		  a.setEmail(r.getString("Email"));
		  java.sql.Date fecha=r.getDate("FechaNac");		  
		  a.setFechaNac(fecha==null?"":fecha.toString());		  
		  a.setDireccion(r.getString("Direccion"));
		  a.setPaisId(r.getInt("idPais"));
		  a.setProvinciaId(r.getInt("idProvincia"));
		  a.setLocalidadId(r.getInt("idLocalidad"));
		  int tel=r.getInt("Telefono");		  
		  a.setTelefono(r.wasNull()?"":String.valueOf(tel));		  
		  a.setCarreraId(r.getInt("idCarrera"));
		  a.setActivo(r.getBoolean("activo"));
		  return a; 
	 }
	 
	 public List<Alumno> listar(String filtro,int limite,int offset)throws Exception{	
		  List<Alumno> lista=new ArrayList<Alumno>();		 
		  String sql=SELECT+" WHERE a.activo=1 AND (CONCAT(a.Nombre,' ',a.Apellido) LIKE ? OR CAST(a.Legajo AS CHAR) LIKE ? OR CAST(a.Dni AS CHAR) LIKE ? OR a.Email LIKE ?) ORDER BY a.Apellido,a.Nombre LIMIT ? OFFSET ?";	 
		  String f="%"+(filtro==null?"":filtro.trim())+"%";		  
		  try(Connection c=Conexion.abrir();PreparedStatement p=c.prepareStatement(sql)){		  
			  for(int i=1;i<=4;i++)
				  p.setString(i,f);			  
			  p.setInt(5,limite);p.setInt(6,offset);			  
			  try(ResultSet r=p.executeQuery()){				
				  while(r.next())
					  lista.add(map(r));				 
				}
			}return lista; 
	 }
	 
	 public int contar(String filtro)throws Exception{
		  String sql="SELECT COUNT(*) FROM alumnos a WHERE a.activo=1 AND (CONCAT(a.Nombre,' ',a.Apellido) LIKE ? OR CAST(a.Legajo AS CHAR) LIKE ? OR CAST(a.Dni AS CHAR) LIKE ? OR a.Email LIKE ?)";	  
		  String f="%"+(filtro==null?"":filtro.trim())+"%";		 
		  try(Connection c=Conexion.abrir();PreparedStatement p=c.prepareStatement(sql)){		 
			  for(int i=1;i<=4;i++)
				  p.setString(i,f);			  
			  try(ResultSet r=p.executeQuery()){			 
				  r.next();return r.getInt(1);				  
			  }
		  }
	 }
	 
	 public Alumno buscarAlumno(int id)throws Exception{
		 try(Connection c=Conexion.abrir();
				 PreparedStatement p=c.prepareStatement(SELECT+" WHERE a.idAlumno=? AND a.activo=1")){		
				 p.setInt(1,id);				 
				 try(ResultSet r=p.executeQuery()){				
					 return r.next()?map(r):null;					 
				}
		  } 
	}
	 
	 public void crear(Alumno a)throws Exception{
	  String sql="INSERT INTO alumnos(Legajo,Dni,Nombre,Apellido,FechaNac,Direccion,idPais,idProvincia,idLocalidad,Email,Telefono,idCarrera,activo) VALUES(?,?,?,?,?,?,?,?,?,?,?,?,1)";
	  try(Connection c=Conexion.abrir();PreparedStatement p=c.prepareStatement(sql)){
			  setDatos(p,a);			  
			  p.executeUpdate();			  
		 }
	 }
	 
	 public void modificar(Alumno a)throws Exception{
		  String sql="UPDATE alumnos SET Legajo=?,Dni=?,Nombre=?,Apellido=?,FechaNac=?,Direccion=?,idPais=?,idProvincia=?,idLocalidad=?,Email=?,Telefono=?,idCarrera=? WHERE idAlumno=? AND activo=1";
		  try(Connection c=Conexion.abrir();PreparedStatement p=c.prepareStatement(sql)){
			  setDatos(p,a);			  
			  p.setInt(13,a.getId());			  
			  if(p.executeUpdate()!=1)throw new SQLException("No se encontró el alumno activo para modificar.");			  
		  }
	 }
	 
	 private void setDatos(PreparedStatement p,Alumno a)throws SQLException{	
		  p.setInt(1,a.getLegajo());
		  p.setInt(2,a.getDni());
		  p.setString(3,a.getNombre().trim());
		  p.setString(4,a.getApellido().trim());		 
		  if(a.getFechaNac()==null||a.getFechaNac().trim().isEmpty())		
			  p.setNull(5,Types.DATE);		  
		  else 
			  p.setDate(5,java.sql.Date.valueOf(a.getFechaNac())); 
		  p.setString(6,a.getDireccion());
		  p.setInt(7,a.getPaisId());
		  p.setInt(8,a.getProvinciaId());
		  p.setInt(9,a.getLocalidadId());
		  p.setString(10,a.getEmail().trim());		  
		  if(a.getTelefono()==null||a.getTelefono().trim().isEmpty())
			  p.setNull(11,Types.INTEGER);		 
		  else 
			  p.setInt(11,Integer.parseInt(a.getTelefono()));			
		  p.setInt(12,a.getCarreraId());
	 }
	 
	 public boolean bajaLogica(int id)throws Exception{	
		 try(Connection c=Conexion.abrir();PreparedStatement p=c.prepareStatement("UPDATE alumnos SET activo=0 WHERE idAlumno=? AND activo=1")){
			 p.setInt(1,id);			 
			 return p.executeUpdate()>0;			 
		 }
	}
	 
	 
	
	 public List<OpcionCatalogo> listarPaises() throws Exception {	
		 return listarCatalogo("SELECT idPais,descripcion,0 AS padre FROM paises ORDER BY descripcion");		 
	}
	 public List<OpcionCatalogo> listarProvincias() throws Exception {
		 return listarCatalogo("SELECT idProvincia,descripcion,idPais AS padre FROM provincias ORDER BY descripcion");		 
	 }
	 public List<OpcionCatalogo> listarLocalidades() throws Exception {
		 return listarCatalogo("SELECT idLocalidad,descripcion,idProvincia AS padre FROM localidades ORDER BY descripcion");		
	}
	 
	 
	 private List<OpcionCatalogo> listarCatalogo(String sql) throws Exception {	
		  List<OpcionCatalogo> lista=new ArrayList<OpcionCatalogo>();		  
		  try(Connection c=Conexion.abrir();PreparedStatement p=c.prepareStatement(sql);ResultSet rs=p.executeQuery()){		 
			  while(rs.next())lista.add(new OpcionCatalogo(rs.getInt(1),rs.getString(2),rs.getInt(3)));			  
		  } return lista;		 
	 }
	
	 
	 
	 
	 
	 
	 public boolean existeDni(int dni,int idAlumno)throws Exception{
		  String sql="SELECT 1 FROM alumnos WHERE Dni=? AND idAlumno<>? UNION ALL SELECT 1 FROM docentes WHERE Dni=?";
		  try(Connection c=Conexion.abrir();PreparedStatement p=c.prepareStatement(sql)){		  
			  p.setInt(1,dni);p.setInt(2,idAlumno);p.setInt(3,dni);
			  try(ResultSet r=p.executeQuery()){			 
				  return r.next();				  
			  }
		  }
	 }
}
