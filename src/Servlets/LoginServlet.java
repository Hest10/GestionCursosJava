package Servlets;

import negocioImpl.AutenticacionNegocioImpl;
import entidades.Usuario;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private final AutenticacionNegocioImpl negocio = new AutenticacionNegocioImpl();
    

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {	 
    	request.setCharacterEncoding("UTF-8"); 
        String usuario = request.getParameter("usuario");        
        String clave = request.getParameter("clave");        
        String returnTo = request.getParameter("returnTo");               
        try {       
            if (negocio.loginAdmin(usuario, clave)) {            
                crearSesion(request, "ADMIN", null, "Administrador");               
                response.sendRedirect(destinoSeguro(request, returnTo, true));               
                return;
             }
           
            int id = Integer.parseInt(usuario);            
            Usuario u = negocio.loginDocente(id, clave);            
            if (u != null) {            
                crearSesion(request, u.getPerfil(), u.getDocenteId(), u.getNombre());                
                response.sendRedirect(destinoSeguro(request, returnTo, false));               
                return;                
            }
            request.setAttribute("error", "Usuario o contraseña incorrectos.");           
        } catch (NumberFormatException e) {
            request.setAttribute("error", "Usuario o contraseña incorrectos.");            
        } catch (Exception e) {
            throw new ServletException(e);
        }
        request.setAttribute("returnTo", returnTo);        
        request.getRequestDispatcher("/login.jsp").forward(request, response);        
    }

    private void crearSesion(HttpServletRequest request, String perfil, Integer docenteId, String nombre) {   
        HttpSession anterior = request.getSession(false);       
        if (anterior != null) anterior.invalidate();        
        HttpSession sesion = request.getSession(true);        
        sesion.setAttribute("perfil", perfil);       
        if (docenteId != null) sesion.setAttribute("docenteId", docenteId);       
        sesion.setAttribute("nombre", nombre);        
        sesion.setMaxInactiveInterval(30 * 60);        
    }

    
    private String destinoSeguro(HttpServletRequest request, String destino, boolean admin) {   
        String porDefecto = admin ? "/admin/alumnos" : "/docente/cursos";       
        if (destino == null || destino.trim().isEmpty())         
        	return request.getContextPath() + porDefecto;        	
        String context = request.getContextPath();       
        if (!destino.startsWith(context + "/") || destino.startsWith("//") || destino.contains("\\")) {        
            return request.getContextPath() + porDefecto;            
        }
        String ruta = destino.substring(context.length());       
        if (admin && ruta.startsWith("/admin/")) return destino;        
        if (!admin && ruta.startsWith("/docente/")) return destino;        
        return request.getContextPath() + porDefecto;        
    }
}
