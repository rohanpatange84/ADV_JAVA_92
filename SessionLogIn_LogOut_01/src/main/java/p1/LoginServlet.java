package p1;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public LoginServlet() {
		super();

	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		// head
		out.print("<h1>");
		out.print("<a href='index.html'>" + "LOGIN &nbsp&nbsp&nbsp" + "</a>");
		out.print("<a href='profile'>" + "PROFILE &nbsp&nbsp&nbsp" + "</a>");
		out.print("<a href='logout'>" + "LOGOUT  &nbsp&nbsp&nbsp" + "</a>");
		out.print("</h1>");

		String name = request.getParameter("name");

		String pass = request.getParameter("password");

		if (name.equals("Rohan") && pass.equals("7666")) {

			out.print("<h1>" + "WELCOME " + name + " </h1>");
			HttpSession session = request.getSession();
			session.setAttribute("user", name);

		} else {

			out.print("<h1>" + "Invalid Credentials.... " + "</h1> <br>");
			out.print("<h1>" + "Please Relogin Again !!! " + "</h1> <br>");
			request.getRequestDispatcher("index.html").include(request, response);

		}

	}

}
