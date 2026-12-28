package Servlets;
import javax.servlet.annotation.*;import javax.servlet.http.*;import java.io.IOException;
@WebServlet("/logout") public class LogoutServlet extends HttpServlet{

		protected void doGet(HttpServletRequest request,HttpServletResponse response)throws IOException{
			 HttpSession s=request.getSession(false);			 
			 if(s!=null)
				 s.invalidate();			
			 response.setHeader("Cache-Control","no-cache, no-store, must-revalidate");
			 response.setHeader("Pragma","no-cache");			
			 response.sendRedirect(request.getContextPath()+"/");			 
		}
		 
		 protected void doPost(HttpServletRequest request,HttpServletResponse response)throws IOException{
			 doGet(request,response);
		}
}
