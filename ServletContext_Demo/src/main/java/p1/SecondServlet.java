package p1;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/second")
public class SecondServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
   
    public SecondServlet() {
       
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		response.setContentType("text/html");
		
		PrintWriter out = response.getWriter();
		
		ServletContext context = request.getServletContext();
		
		Student s1 = (Student) context.getAttribute("student");
		
		out.print("<h1>"+"Welcome to Second_Page"+"</h1>");
		
		out.print("<h1>"+s1.getRollno()+"</h1>");
		out.print("<h1>"+s1.getName()+"</h1>");
		out.print("<h1>"+s1.getMarks()+"</h1>");
		
		
		
	}

}
