package DAOImpl;

import DAO.DocenteDAO;
import entidades.Docente;
import entidades.OpcionCatalogo;
import java.sql.*;
import java.util.*;

public class DocenteDAOImpl implements DocenteDAO {
    private static final String SELECT = "SELECT d.*, COALESCE(u.idusuarios,0) usuarioId, pa.descripcion AS paisDescripcion, pr.descripcion AS provinciaDescripcion, lo.descripcion AS localidadDescripcion FROM docentes d LEFT JOIN usuarios u ON u.idDocente_Usuario=d.idDocente LEFT JOIN paises pa ON pa.idPais=d.idPais LEFT JOIN provincias pr ON pr.idProvincia=d.idProvincia LEFT JOIN localidades lo ON lo.idLocalidad=d.idLocalidad ";
    private Docente map(ResultSet r) throws SQLException {    	
        Docente d = new Docente();
        d.setId(r.getInt("idDocente")); 
        d.setLegajo(r.getInt("Legajo")); 
        d.setDni(r.getInt("Dni"));
        d.setNombre(r.getString("Nombre"));
        d.setApellido(r.getString("Apellido"));
        java.sql.Date fecha=r.getDate("FechaNac"); 
        d.setFechaNac(fecha==null?"":fecha.toString());
        d.setDireccion(r.getString("Direccion")); 
        d.setPaisId(r.getInt("idPais"));
        d.setProvinciaId(r.getInt("idProvincia")); 
        d.setLocalidadId(r.getInt("idLocalidad"));
        d.setEmail(r.getString("Email")); 
        d.setTelefono(r.getString("Telefono"));
        d.setCarreraId(r.getInt("idCarrera")); 
        d.setActivo(r.getBoolean("activo"));
        d.setPaisDescripcion(r.getString("paisDescripcion")); 
        d.setProvinciaDescripcion(r.getString("provinciaDescripcion")); 
        d.setLocalidadDescripcion(r.getString("localidadDescripcion"));
        d.setUsuarioId(r.getInt("usuarioId")); return d;
    }
    public List<Docente> listar(String filtro,int pagina,int offset)throws Exception {	
    	String sql=SELECT+" WHERE d.activo=1 AND (d.Nombre LIKE ? OR d.Apellido LIKE ? OR CAST(d.Legajo AS CHAR) LIKE ? OR CAST(d.Dni AS CHAR) LIKE ? OR d.Email LIKE ?) ORDER BY d.Apellido,d.Nombre LIMIT ? OFFSET ?";
        List<Docente> lista=new ArrayList<Docente>(); 
        String f="%"+(filtro==null?"":filtro.trim())+"%";
        try(Connection c=Conexion.abrir();PreparedStatement p=c.prepareStatement(sql)){
            for(int i=1;i<=5;i++)
            	p.setString(i,f);
            p.setInt(6,offset);p.setInt(7,(pagina-1)*offset);
            try(ResultSet r=p.executeQuery()){
            	while(r.next())
            		lista.add(map(r));
            }
        }return lista;
    }
    
    
    public int contar(String filtro)throws Exception {   
        String sql="SELECT COUNT(*) FROM docentes d WHERE d.activo=1 AND (d.Nombre LIKE ? OR d.Apellido LIKE ? OR CAST(d.Legajo AS CHAR) LIKE ? OR CAST(d.Dni AS CHAR) LIKE ? OR d.Email LIKE ?)";
        String f="%"+(filtro==null?"":filtro.trim())+"%";
        try(Connection c=Conexion.abrir();PreparedStatement p=c.prepareStatement(sql)){
        	for(int i=1;i<=5;i++)
        		p.setString(i,f);
        	try(ResultSet r=p.executeQuery()){
        		r.next();return r.getInt(1);
        	}
        }
    }
    
    public Docente buscarDocente(int id)throws Exception {    
        try(Connection c=Conexion.abrir();
        		PreparedStatement p=c.prepareStatement(SELECT+" WHERE d.idDocente=? AND d.activo=1")){
        	p.setInt(1,id);
        	try(ResultSet r=p.executeQuery()){
        		return r.next()?map(r):null;
        	}
        }
    }
    
    public int crear(Docente d,String clave)throws Exception {   
        String sql="INSERT INTO docentes (Legajo,Dni,Nombre,Apellido,FechaNac,Direccion,idPais,idProvincia,idLocalidad,Email,Telefono,idCarrera,activo) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,1)";
        try(Connection c=Conexion.abrir()){       
            c.setAutoCommit(false);            
            try {
                int id;
                try(PreparedStatement p=c.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS)){               	
                    asignarValorDocente(p,d);                    
                    p.executeUpdate();                    
                    try(ResultSet rs=p.getGeneratedKeys()){                   
                    	if(!rs.next())                    	
                    		throw new SQLException("No se generó el ID del docente");
                    	id=rs.getInt(1);                    	
                    }
                }
                try(PreparedStatement p=c.prepareStatement("INSERT INTO usuarios(contrasenia,idDocente_Usuario) VALUES(?,?)",Statement.RETURN_GENERATED_KEYS)){
                    p.setString(1,clave);p.setInt(2,id);
                    p.executeUpdate();                   
                }
                c.commit();               
                return id;                
            }catch(Exception e){
            	try { c.rollback(); } catch (Exception rollback) { e.addSuppressed(rollback); }            	
            	throw e;
            }finally{c.setAutoCommit(true);}
        }
    }
    
    private void asignarValorDocente(PreparedStatement p,Docente d)throws SQLException {    
        p.setInt(1,d.getLegajo());        
        p.setInt(2,d.getDni());
        p.setString(3,d.getNombre());
        p.setString(4,d.getApellido());
        if(d.getFechaNac()==null||d.getFechaNac().trim().isEmpty())
        	p.setNull(5,Types.DATE);	       
        else 
        	p.setDate(5,java.sql.Date.valueOf(d.getFechaNac()));        	
        p.setString(6,d.getDireccion());
        p.setInt(7,d.getPaisId());
        p.setInt(8,d.getProvinciaId());
        p.setInt(9,d.getLocalidadId());
        p.setString(10,d.getEmail());
        p.setString(11,d.getTelefono());
        p.setInt(12,d.getCarreraId());
    }
    
    public void modificar(Docente d,String nuevaClave)throws Exception {
        String sql="UPDATE docentes SET Legajo=?,Dni=?,Nombre=?,Apellido=?,FechaNac=?,Direccion=?,idPais=?,idProvincia=?,idLocalidad=?,Email=?,Telefono=?,idCarrera=? WHERE idDocente=? AND activo=1";
        try(Connection c=Conexion.abrir()){        	
        	c.setAutoCommit(false);        	
        	try{
        			try(PreparedStatement pDoce=c.prepareStatement(sql)){        			
        				asignarValorDocente(pDoce,d);        				
        				pDoce.setInt(13,d.getId());        				
        				if(pDoce.executeUpdate()!=1)throw new SQLException("Docente inexistente o inactivo");        				
        			}
        			if(nuevaClave!=null&&!nuevaClave.trim().isEmpty()){        			
        				try(PreparedStatement pUser=c.prepareStatement("UPDATE usuarios SET contrasenia=? WHERE idDocente_Usuario=?")){
        					pUser.setString(1,nuevaClave);
        					pUser.setInt(2,d.getId());        					
        					if(pUser.executeUpdate()!=1)throw new SQLException("No se encontró la cuenta del docente");        					
        				}
        			}
            c.commit();            
        	}catch(Exception e){c.rollback();throw e;}finally{c.setAutoCommit(true);  }        	
        }
    }
    
    
    public void darDeBaja(int id)throws Exception {
        try(Connection c=Conexion.abrir()){c.setAutoCommit(false);try{
            try(PreparedStatement p=c.prepareStatement("UPDATE docentes SET activo=0 WHERE idDocente=? AND activo=1")){
            	p.setInt(1,id);
            	if(p.executeUpdate()!=1)throw new SQLException("Docente inexistente o inactivo");
            }            
            c.commit();
        }catch(Exception e){c.rollback();throw e;}finally{c.setAutoCommit(true);}}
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
        try(Connection c=Conexion.abrir(); PreparedStatement p=c.prepareStatement(sql); ResultSet r=p.executeQuery()) {
            while(r.next()) lista.add(new OpcionCatalogo(r.getInt(1),r.getString(2),r.getInt(3)));
        }
        return lista;
    }
   
    
    public boolean existeDni(int dni,int idDocente)throws Exception {
        String sql="SELECT 1 FROM docentes WHERE Dni=? AND idDocente<>? UNION ALL SELECT 1 FROM alumnos WHERE Dni=?";
        try(Connection c=Conexion.abrir();PreparedStatement p=c.prepareStatement(sql)){
            p.setInt(1,dni);p.setInt(2,idDocente);p.setInt(3,dni);
            try(ResultSet r=p.executeQuery()){return r.next();}
        }
    }
}
