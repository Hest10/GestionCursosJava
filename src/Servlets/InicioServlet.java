package Servlets;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("")
public class InicioServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        String returnTo = request.getParameter("returnTo");        
        if (returnTo != null && !returnTo.trim().isEmpty()) {        
            request.setAttribute("returnTo", returnTo);            
        }
        request.getRequestDispatcher("/login.jsp").forward(request, response);       
    }
}
