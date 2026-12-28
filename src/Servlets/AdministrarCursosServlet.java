package Servlets;
import negocio.CursoNegocio;import negocioImpl.CursoNegocioImpl;import javax.servlet.*;import javax.servlet.annotation.*;import javax.servlet.http.*;import java.io.IOException;import java.util.*;


@WebServlet("/admin/cursos") public class AdministrarCursosServlet extends HttpServlet{
	 private CursoNegocio negocio=new CursoNegocioImpl();
	
	 protected void doGet(HttpServletRequest request,HttpServletResponse response)
			 throws ServletException,IOException{
				try{
					 request.setAttribute("cursos",negocio.listarCursos());					
					 List<Map<String,String>> materias=negocio.listarMaterias(),docentes=negocio.listarDocentes();					 
				  request.setAttribute("materias",materias);				 
				  request.setAttribute("docentes",docentes);
				  request.getRequestDispatcher("/admin-cursos.jsp").forward(request,response);				  
				 }catch(Exception e){
					 throw new ServletException(e);					 
				}
		 	}
 
 
	 protected void doPost(HttpServletRequest request,HttpServletResponse response)throws ServletException,IOException{	
		 try{  
			 negocio.agregar(request.getParameter("descripcion"),Integer.parseInt(request.getParameter("materia")),Integer.parseInt(request.getParameter("docente")),Integer.parseInt(request.getParameter("anio")),Integer.parseInt(request.getParameter("semestre")),Integer.parseInt(request.getParameter("capacidad")));			 
			 request.getSession().setAttribute("mensaje","Curso agregado correctamente.");			 
			 response.sendRedirect(request.getContextPath()+"/admin/cursos");			 
		}catch(Exception e){
			request.setAttribute("error","No se pudo crear el curso. Verifique los datos.");
			 doGet(request,response);			 
		}
	}
}
