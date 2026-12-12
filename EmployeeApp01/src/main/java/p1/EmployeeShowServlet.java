package p1;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class EmployeeShowServlet extends HttpServlet {
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		resp.setContentType("text/html");
		PrintWriter out= resp.getWriter();
		
		String id = req.getParameter("id");
		String name = req.getParameter("name");
		String sallary = req.getParameter("sallary");
		String date = req.getParameter("date");
		String time = req.getParameter("time");

		out.print("<h1>"+id+"</h1>");
		out.print("<h1>"+name+"</h1>");
		out.print("<h1>"+sallary+"</h1>");
		out.print("<h1>"+date+"</h1>");
		out.print("<h1>"+time+"</h1>");
		
		
		
		
		
		
	}

}
