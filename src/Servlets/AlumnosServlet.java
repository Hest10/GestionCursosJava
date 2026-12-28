package Servlets;

import negocioImpl.AlumnoNegocioImpl;
import entidades.Alumno;
import entidades.OpcionCatalogo;
import java.util.List;
import negocio.AlumnoNegocio;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.Date;

@WebServlet("/admin/alumnos")
public class AlumnosServlet extends HttpServlet {
	 private static final long serialVersionUID=1L;
	 private final AlumnoNegocio negocio=new AlumnoNegocioImpl();
	 
	 private static final int TAMMAXPAG=10;
	
	 protected void doGet(HttpServletRequest request,HttpServletResponse response)throws ServletException,IOException{
	try{
		request.setCharacterEncoding("UTF-8");response.setCharacterEncoding("UTF-8");		
	   String filtro=request.getParameter("buscar");	   
	   if(filtro==null)filtro="";	  
	   int paginajsp=1;	   
	   try{paginajsp=Math.max(1,Integer.parseInt(request.getParameter("pagina")));	  
	   }catch(Exception ignored){}	   
	   int totalregistros=negocio.contar(filtro);
	   int totaldepaginas=Math.max(1,(int)Math.ceil(totalregistros/(double)TAMMAXPAG));	   
	   if(paginajsp>totaldepaginas)paginajsp=totaldepaginas;	   
	   request.setAttribute("paises",negocio.listarPaises());	   
	   request.setAttribute("provincias",negocio.listarProvincias());
	   request.setAttribute("localidades",negocio.listarLocalidades());
	   request.setAttribute("alumnos",negocio.listar(filtro,TAMMAXPAG,(paginajsp-1)*TAMMAXPAG));	   
	   request.setAttribute("buscar",filtro);
	   request.setAttribute("pagina",paginajsp);
	   request.setAttribute("paginas",totaldepaginas);	  	   
	   String editar=request.getParameter("editar");	   
	   if(editar!=null){		   
		   try{
			   Alumno a=negocio.buscarAlumno(Integer.parseInt(editar));			   
			   if(a!=null)			   
		   			request.setAttribute("alumnoEditar",a);			   		
		   		else 
		   			request.setAttribute("error","El alumno solicitado no existe o está dado de baja.");			   		
		   }catch(NumberFormatException e){
		   		request.setAttribute("error","Identificador de alumno inválido.");
		   	}
		 }
	   request.getRequestDispatcher("/alumnos.jsp").forward(request,response);	   
	  }catch(Exception e){
		  throw new ServletException("No se pudo cargar la gestión de alumnos.",e);
		  }
	 }
	 
	 protected void doPost(HttpServletRequest request,HttpServletResponse response)throws ServletException,IOException{	 
	 request.setCharacterEncoding("UTF-8");response.setCharacterEncoding("UTF-8");
	 String accion=request.getParameter("accion");	 
	  try{
	   if("baja".equals(accion)){		
		   if(negocio.bajaLogica(Integer.parseInt(request.getParameter("id"))))		   
		   mensaje(request,"Alumno dado de baja correctamente.");		   
		   	else mensaje(request,"El alumno ya estaba dado de baja o no existe.");}
	   else if("crear".equals(accion)){		
		   Alumno a=leer(request);		   
		   negocio.crear(a); 		   
		   mensaje(request,"Se agregó correctamente el alumno a la base de datos.");
		}	   
	   else if("modificar".equals(accion)){		
		   Alumno a=leer(request);		   
		   a.setId(Integer.parseInt(request.getParameter("id")));		  
		   negocio.modificar(a);		  
		   mensaje(request,"Los datos del alumno se modificaron correctamente.");
		}
	   else throw new Exception("Acción de alumnos no reconocida.");	   
	   response.sendRedirect(request.getContextPath()+"/admin/alumnos");	  
	  }catch(Exception e){
	   String texto=e.getMessage();	  
	   if(texto==null||texto.trim().isEmpty())		
		   texto="No se pudo guardar el alumno. Verifique que legajo y DNI no estén duplicados y que los IDs relacionados existan.";
	   request.setAttribute("error",texto);	   
	   doGet(request,response);	  
	  	}
	 }
	 
	 
	 
	 
	 
	 private void mensaje(HttpServletRequest request,String texto){
		 request.getSession().setAttribute("mensaje",texto);
	}
	 
	 private Alumno leer(HttpServletRequest request)throws Exception{	
	Alumno a=new Alumno();
	  a.setLegajo(Integer.parseInt(request.getParameter("legajo")));
	  a.setDni(Integer.parseInt(request.getParameter("dni")));
	  a.setNombre(limpiar(request.getParameter("nombre")));
	  a.setApellido(limpiar(request.getParameter("apellido")));
	  a.setFechaNac(limpiar(request.getParameter("fechaNac")));
	  a.setDireccion(limpiar(request.getParameter("direccion")));
	  a.setPaisId(Integer.parseInt(request.getParameter("pais")));
	  a.setProvinciaId(Integer.parseInt(request.getParameter("provincia")));
	  a.setLocalidadId(Integer.parseInt(request.getParameter("localidad")));
	  a.setEmail(limpiar(request.getParameter("email")));
	  a.setTelefono(limpiar(request.getParameter("telefono")));
	  a.setCarreraId(Integer.parseInt(request.getParameter("carrera")));
	  if(!a.getFechaNac().isEmpty())			
				  Date.valueOf(a.getFechaNac());			     
			  		return a;			  		
	 }
	 
	 private String limpiar(String s){			
				 return s==null?"":s.trim();
			}
}
