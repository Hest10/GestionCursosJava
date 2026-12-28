package Servlets;

import entidades.Docente;
import entidades.OpcionCatalogo;
import negocio.DocenteNegocio;
import negocioImpl.DocenteNegocioImpl;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.Date;

@WebServlet("/admin/docentes")
public class DocentesServlet extends HttpServlet {
	 private static final int TAMMAXPAG=10;
	
	 private final DocenteNegocio negocio=new DocenteNegocioImpl();
	
	 protected void doGet(HttpServletRequest request,HttpServletResponse response)throws ServletException,IOException{	
		  try{
			   request.setCharacterEncoding("UTF-8");
			   String filtro=request.getParameter("buscar");			  
			   if(filtro==null)  filtro="";			   
			   int paginajsp=1;			  
			   try{paginajsp=Math.max(1,Integer.parseInt(request.getParameter("pagina")));			  
			   }catch(Exception ignored){} 			   
			   int totalregistros=negocio.contar(filtro);
			   int totaldepaginas=Math.max(1,(int)Math.ceil(totalregistros/(double)TAMMAXPAG));			  
			   if(paginajsp>totaldepaginas) paginajsp=totaldepaginas;			   
			   request.setAttribute("paises",negocio.listarPaises());			  
			   request.setAttribute("provincias",negocio.listarProvincias());
			   request.setAttribute("localidades",negocio.listarLocalidades());
			   request.setAttribute("docentes",negocio.listar(filtro,paginajsp,TAMMAXPAG));			   
			   request.setAttribute("buscar",filtro);
			   request.setAttribute("pagina",paginajsp);
			   request.setAttribute("paginas",totaldepaginas);			  
			   String editar=request.getParameter("editar");			   
			   if(editar!=null){			   
				   try{
					   Docente d=negocio.buscarDocente(Integer.parseInt(editar));					   
				   		if(d!=null)				   		
				   			request.setAttribute("docenteEditar",d);				   			
				   		else 
				   			request.setAttribute("error","El docente no existe o está dado de baja.");				   			
				   }catch(NumberFormatException e){
					   request.setAttribute("error","Identificador de docente inválido.");
					}
			   }
			   request.getRequestDispatcher("/admin-docentes.jsp").forward(request,response);
		  }catch(Exception e){
			  throw new ServletException("No se pudo listar docentes",e);
		 }
	 }
	 
	 protected void doPost(HttpServletRequest request,HttpServletResponse response)throws ServletException,IOException{
		  request.setCharacterEncoding("UTF-8");
		  String accion=request.getParameter("accion");		 
		  try{
			   if("baja".equals(accion)){				
				    negocio.darDeBaja(Integer.parseInt(request.getParameter("id")));				    
				    request.getSession().setAttribute("mensaje","Docente dado de baja correctamente. La cuenta se conserva y el acceso queda bloqueado.");
			   }else{			
					Docente d=leer(request);					
				    if("crear".equals(accion)){				    
					     int id=negocio.crear(d,request.getParameter("clave"));					     
					     request.getSession().setAttribute("mensaje","Docente agregado correctamente. Usuario asignado: ID "+buscarUsuarioId(id)+". Entregue la contraseña inicial al docente de forma segura."); 
				    }else if("modificar".equals(accion)){				   
					     d.setId(Integer.parseInt(request.getParameter("id")));					     
					     String clave=request.getParameter("clave");					    
					     negocio.modificar(d,clave);					     
					     request.getSession().setAttribute("mensaje","Docente modificado correctamente.");					    
				    }else{throw new Exception("Operación no reconocida.");}				   
			   }
			   response.sendRedirect(request.getContextPath()+"/admin/docentes");return;			  
		  }catch(Exception e){
		   request.setAttribute("error",mensajeSeguro(e));		   
		   doGet(request,response);		   
		  }
	 }
	 
	 
	 private String buscarUsuarioId(int docenteId)throws Exception{	
	  Docente docente=negocio.buscarDocente(docenteId);
	  return docente!=null && docente.getUsuarioId()>0
	      ?String.valueOf(docente.getUsuarioId())
	      :"pendiente";
 }

	 private String mensajeSeguro(Exception e){	
		  String m=e.getMessage();		 
		  if(m==null)		
			  return "No se pudo completar la operación. Verifique los datos.";
		  if(m.toLowerCase().contains("duplicate")||m.toLowerCase().contains("unique"))
			  return "Ya existe un registro con ese legajo, DNI o contraseña. Verifique los datos.";		  		
		  if(m.toLowerCase().contains("foreign key")||m.toLowerCase().contains("constraint"))
			  return "Los IDs de país, provincia, localidad o carrera deben existir en la base de datos.";			
		  return m;		  
	 }
	 
	 private Docente leer(HttpServletRequest request)throws Exception{	
	  Docente d=new Docente();
	  d.setLegajo(Integer.parseInt(request.getParameter("legajo")));
	  d.setDni(Integer.parseInt(request.getParameter("dni")));
	  d.setNombre(limpiar(request.getParameter("nombre")));
	  d.setApellido(limpiar(request.getParameter("apellido")));
	  d.setFechaNac(limpiar(request.getParameter("fechaNac")));
	  d.setDireccion(limpiar(request.getParameter("direccion")));
	  d.setPaisId(Integer.parseInt(request.getParameter("pais")));
	  d.setProvinciaId(Integer.parseInt(request.getParameter("provincia")));
	  d.setLocalidadId(Integer.parseInt(request.getParameter("localidad")));
	  d.setEmail(limpiar(request.getParameter("email")));
	  d.setTelefono(limpiar(request.getParameter("telefono")));
	  d.setCarreraId(Integer.parseInt(request.getParameter("carrera")));
	  if(!d.getFechaNac().isEmpty())	
		  Date.valueOf(d.getFechaNac());	      
	  		return d;	  		
	 }
	 
	 private String limpiar(String s){	
		 return s==null?"":s.trim();
	}
}
