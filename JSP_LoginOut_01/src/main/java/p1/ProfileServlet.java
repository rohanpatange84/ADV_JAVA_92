package p1;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/profile")
public class ProfileServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
   
    public ProfileServlet() {
       
    }


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		
		String name = request.getParameter("name");
		String email=request.getParameter("email");
		String password=request.getParameter("password");
		
		ServletContext application = request.getServletContext();

		if(email.equals(application.getAttribute("email")) && password.equals(application.getAttribute("password"))) {
			request.getRequestDispatcher("profile.jsp").forward(request, response);			
		}else {
			out.print("<h1 style='color: red;'>Wrong password....!</h1>");
			out.print("<h1>");
			out.print("<a href='login.jsp'>"+"home"+"</a>");
			out.print("</h1>");
		}
		
		
	}

}
