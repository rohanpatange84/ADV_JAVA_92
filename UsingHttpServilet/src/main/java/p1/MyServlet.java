package p1;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class MyServlet extends HttpServlet {
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		System.out.println("Hello world");
		resp.setContentType("text/html");
		
		PrintWriter out= resp.getWriter();
		
		
		
		out.print("<html>");
		out.print("<head>");
		out.print("</head>");
		
		out.print("<body>");
		
		out.print("<h1>"+"Hello World"+"</h1>");
		
		out.print("</body>");
		
		out.print("</html>");
	}

}
