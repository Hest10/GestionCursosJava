package Servlets;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.*;

import java.io.IOException;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.annotation.WebServlet;

import javax.servlet.http.HttpSession;

import entidades.Curso;
import negocio.CursoNegocio;
import negocioImpl.CursoNegocioImpl;

@WebServlet("/docente/cursos")
public class CursosDocenteServlet extends HttpServlet {
    private final CursoNegocio negocio = new CursoNegocioImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        HttpSession session = request.getSession(false);       
        if (session == null || !"DOCENTE".equalsIgnoreCase((String) session.getAttribute("perfil"))
                || !(session.getAttribute("docenteId") instanceof Integer)) {       
            response.sendError(HttpServletResponse.SC_FORBIDDEN, "Debe iniciar sesión como docente."); return;           
        }
        try {
            int docenteId = ((Integer) session.getAttribute("docenteId")).intValue();           
            request.setAttribute("cursos", negocio.cursosDocente(docenteId));            
            request.getRequestDispatcher("/cursos-docente.jsp").forward(request, response);            
        } catch (Exception e) {
            throw new ServletException("No se pudieron cargar los cursos del docente.", e);
        }
    }
}
