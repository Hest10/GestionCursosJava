package Servlets;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import negocio.NotaNegocio;
import negocioImpl.NotaNegocioImpl;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


@WebServlet("/docente/notas")
public class NotasServlet extends HttpServlet {
    private final NotaNegocio negocio = new NotaNegocioImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {    
    	request.setCharacterEncoding("UTF-8");     	
        try {        	
            int curso = parsePositive(request.getParameter("curso"), "Curso inválido.");           
            int docente = docenteSesion(request, response);            
            if (docente < 0) return;
            if (!negocio.docenteTieneCurso(curso, docente)) {             
            	response.sendError(HttpServletResponse.SC_FORBIDDEN); return;             	
            }            
            request.setAttribute("curso", curso);            
            request.setAttribute("alumnos", negocio.listarAlumnos(curso));            
            request.getRequestDispatcher("/notas.jsp").forward(request, response);           
        } catch (NumberFormatException e) {       
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Identificador de curso inválido.");
        } catch (Exception e) {        
            throw new ServletException("No se pudieron cargar los alumnos y las notas del curso.", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {    
    	request.setCharacterEncoding("UTF-8");
        int curso;        
        try { curso = parsePositive(request.getParameter("curso"), "Curso inválido.");         
        }catch (Exception e) { response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Identificador de curso inválido."); return; }
        int docente = docenteSesion(request, response);
        if (docente < 0) return;        
        try {
            if (!negocio.docenteTieneCurso(curso, docente)) {
                response.sendError(HttpServletResponse.SC_FORBIDDEN);
                return;
            }
            String[] ids = request.getParameterValues("id");           
            Map<String, String> notas = new HashMap<String, String>();            
            if (ids != null) {            
                for (String raw : ids) {               
                    int id = parsePositive(raw, "Inscripción inválida.");                   
                    notas.put("p1_" + id, request.getParameter("p1_" + id));                   
                    notas.put("p2_" + id, request.getParameter("p2_" + id));
                    notas.put("r1_" + id, request.getParameter("r1_" + id));                    
                    notas.put("r2_" + id, request.getParameter("r2_" + id));
                }
            }
            negocio.guardarNotas(curso, docente, ids, notas);            
            request.getSession().setAttribute("mensaje", "Notas guardadas correctamente.");
            response.sendRedirect(request.getContextPath() + "/docente/notas?curso=" + curso);            
        } catch (IllegalArgumentException e) {        
            request.getSession().setAttribute("mensajeError", e.getMessage());            
            response.sendRedirect(request.getContextPath() + "/docente/notas?curso=" + curso);
        } catch (Exception e) {        
            throw new ServletException("No se pudieron guardar las notas.", e);
        }
    }

    private int docenteSesion(HttpServletRequest request, HttpServletResponse response) throws IOException {   
        HttpSession s = request.getSession(false);        
        if (s == null || !"DOCENTE".equalsIgnoreCase((String) s.getAttribute("perfil")) || !(s.getAttribute("docenteId") instanceof Integer)) {
        	response.sendError(HttpServletResponse.SC_FORBIDDEN, "Debe iniciar sesión como docente."); return -1;        	
        }
        return ((Integer) s.getAttribute("docenteId")).intValue();        
    }

    private int parsePositive(String s, String message) {   
        int n = Integer.parseInt(s);        
        if (n < 1) throw new IllegalArgumentException(message);        
        return n;        
    }
}
