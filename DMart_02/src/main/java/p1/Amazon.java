package p1;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/amazon")
public class Amazon extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public Amazon() {
		super();

	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		
		ArrayList<String> item =  new ArrayList<>();
		
		ServletContext session = request.getServletContext();


		out.print("<h1>");
		out.print("<a href='login'>" + "LOGIN &nbsp&nbsp&nbsp" + "</a>");
		
		out.print("</h1>");

		String name = request.getParameter("name");

		String pass = request.getParameter("password");
		
		

		if (name.equals("Rohan") && pass.equals("7666")) {
			
			session.setAttribute("user", name);
			session.setAttribute("pass", pass);

			out.print("<h1>" + "WELCOME " + name + " </h1>");
			
			
		
			
			out.print("<form action=\"profile\" method=\"get\">\r\n"
					+ "\r\n"
					+ "  <input type=\"checkbox\" id=\"vehicle1\" name=\"vehicle1\" value=\"Bike\">\r\n"
					+ "  <label for=\"vehicle1\"> I have a bike</label><br>\r\n"
					+ "  <input type=\"checkbox\" id=\"vehicle2\" name=\"vehicle2\" value=\"Car\">\r\n"
					+ "  <label for=\"vehicle2\"> I have a car</label><br>\r\n"
					+ "  <input type=\"checkbox\" id=\"vehicle3\" name=\"vehicle3\" value=\"Boat\">\r\n"
					+ "  <label for=\"vehicle3\"> I have a boat</label><br>\r\n"
					+ "  <input type=\"checkbox\" id=\"vehicle4\" name=\"vehicle4\" value=\"Aeroplane\">\r\n"
					+ "  <label for=\"vehicle4\"> I have a Aeroplane</label><br>\r\n"
					+ "  <input type=\"checkbox\" id=\"vehicle5\" name=\"vehicle5\" value=\"Cycle\">\r\n"
					+ "  <label for=\"vehicle5\"> I have a Cycle</label><br>\r\n"
					+ "  \r\n"
					+ " <input type=\"submit\" value=\"ADD\">\r\n"
					+ "\r\n"
					+ "\r\n"
					+ "\r\n"
					+ "</form>");
		

			
			
	
			session.setAttribute("product", item);

		} else {

			out.print("<h1>" + "Invalid Credentials.... " + "</h1> <br>");
			out.print("<h1>" + "Please Relogin Again !!! " + "</h1> <br>");
			request.getRequestDispatcher("index.html").include(request, response);

		}

	}

}
