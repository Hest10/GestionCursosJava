package Servlets;
import negocio.CursoAlumnoNegocio;
import negocioImpl.CursoAlumnoNegocioImpl;import java.io.IOException;import java.util.Map;import javax.servlet.ServletException;import javax.servlet.http.*;

import DAO.CursoAlumnoDAO;


public class AdministrarCursoAlumnosServlet extends HttpServlet {
 private CursoAlumnoNegocio servicio=new CursoAlumnoNegocioImpl();

 protected void doGet(HttpServletRequest request,HttpServletResponse response)throws ServletException,IOException { 	  
	 try{	
			  int id=Integer.parseInt(request.getParameter("curso"));			  
			  Map<String,Object> curso=servicio.obtenerCurso(id);			  
			  if(curso==null){			  
				  response.sendError(404,"Curso inexistente o inactivo");				 
				  return; 				  
			  }request.setAttribute("curso",curso);			 
			  request.setAttribute("alumnos",servicio.listarAlumnos(id));			  
			  request.getRequestDispatcher("/admin-curso-alumnos.jsp").forward(request,response);			  
		}catch(NumberFormatException e){
				  response.sendError(400,"Identificador de curso inválido");				 
		}catch(Exception e){
				  throw new ServletException(e);				  
		}
 }
 protected void doPost(HttpServletRequest request,HttpServletResponse response)throws ServletException,IOException { 
  request.setCharacterEncoding("UTF-8");  
  try{
		  int id=Integer.parseInt(request.getParameter("curso"));		 
		  Map<String,Object> curso=servicio.obtenerCurso(id);		  
		  if(curso==null){response.sendError(404);return;		 
		  }String[] valores=request.getParameterValues("alumno");		  
		  int[] alumnos=new int[valores==null?0:valores.length];		  
		  for(int i=0;i<alumnos.length;i++)		  
			  alumnos[i]=Integer.parseInt(valores[i]);		  	  
		  servicio.guardarInscripcion(id,(Integer)curso.get("capacidad"),alumnos);		  
		  request.getSession().setAttribute("mensaje","La inscripción de alumnos se guardó correctamente.");		 
		  response.sendRedirect(request.getContextPath()+"/admin/curso-alumnos?curso="+id);		  
	  }catch(IllegalArgumentException e){	
		  request.getSession().setAttribute("errorCursoAlumnos",e.getMessage());		  
		  String id=request.getParameter("curso");		 
		  response.sendRedirect(request.getContextPath()+"/admin/curso-alumnos?curso="+id);		  
	  }catch(Exception e){
		  throw new ServletException(e);		  
	  }
 }
}
