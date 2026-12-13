package p1;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class TicketShowServlet extends HttpServlet{
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		resp.setContentType("text/html");

		PrintWriter out = resp.getWriter();
		
		String from = req.getParameter("from");
		String to = req.getParameter("to");
		String date = req.getParameter("date");
		String birth = req.getParameter("birth");
		
		out.print("<h1>"+from+"</h1>");
		out.print("<h1>"+to+"</h1>");
		out.print("<h1>"+date+"</h1>");
		out.print("<h1>"+birth+"</h1>");
		
		
	}

}
