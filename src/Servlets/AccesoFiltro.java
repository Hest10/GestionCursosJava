package Servlets;

import java.io.IOException;
import java.net.URLEncoder;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


@WebFilter("/*")
public class AccesoFiltro implements Filter {
    @Override
    public void doFilter(javax.servlet.ServletRequest request, javax.servlet.ServletResponse response,
                         FilterChain chain) throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;        
        String context = req.getContextPath();        
        String uri = req.getRequestURI().substring(context.length());       
        if (uri.equals("/") || uri.equals("/login") || uri.startsWith("/css/") || uri.startsWith("/images/")) {       
            chain.doFilter(request, response);            
            return;            
        }

        HttpSession session = req.getSession(false);        
        String perfil = session == null ? null : (String) session.getAttribute("perfil");        
        if (perfil == null || perfil.trim().isEmpty()) {           
            String destino = req.getRequestURI();           
            if (req.getQueryString() != null && !req.getQueryString().isEmpty()) {            
                destino += "?" + req.getQueryString();               
            }/*Desactiva la caché*/
            resp.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");            
            resp.setHeader("Pragma", "no-cache");
            resp.setDateHeader("Expires", 0);           
            resp.sendRedirect(context + "/?returnTo=" + URLEncoder.encode(destino, "UTF-8"));            
            return; /* termina aqui y no sigue ejecutando código a continuación */
        }

        if (uri.startsWith("/admin/") && !"ADMIN".equalsIgnoreCase(perfil)) {        
            resp.sendError(HttpServletResponse.SC_FORBIDDEN);
            /* El filtro responde:			SC_FORBIDDEN			que corresponde a HTTP:			403 Forbidden */
            return; /*Se termina ahi la aplicación y evita seguir leyendo código*/
        }
        if (uri.startsWith("/docente/") && !"DOCENTE".equalsIgnoreCase(perfil)) {        	
            resp.sendError(HttpServletResponse.SC_FORBIDDEN);            
            return; 
        }

        // Evita que el navegador reutilice una pantalla protegida tras cerrar sesión.
        resp.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
        resp.setHeader("Pragma", "no-cache");
        resp.setDateHeader("Expires", 0);        
        chain.doFilter(request, response);       
    }

   
    @Override public void init(FilterConfig config) throws ServletException { }    
    @Override public void destroy() { }    
}
