package p1;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class StudentShowServlet extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		resp.setContentType("text/html");

		PrintWriter out = resp.getWriter();

		String id = req.getParameter("id");
		String name = req.getParameter("name");
		String marks = req.getParameter("marks");
		String email = req.getParameter("email");
		String date = req.getParameter("date");

		out.print("<h1>" + id + "</h1>");
		out.print("<h1>" + name + "</h1>");
		out.print("<h1>" + marks + "</h1>");
		out.print("<h1>"+email+"</h1>");
		out.print("<h1>"+date+"</h1>");

	}

}
