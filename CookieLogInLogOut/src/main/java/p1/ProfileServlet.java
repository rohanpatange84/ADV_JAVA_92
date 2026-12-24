package p1;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/profile")
public class ProfileServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public ProfileServlet() {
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

		Cookie[] ck = request.getCookies();
		boolean light = false;

		if (ck != null) {
			for (Cookie cookie : ck) {
				if (cookie.getName().equals("ckid")) {
					light = true;
					out.print("<h1>" + "WELCOME To Profile " + cookie.getValue() + " </h1>");
				}
			}
		}

		if (!light) {
			out.print("<h1>" + "Session Invalid " + "</h1> <br>");
			out.print("<h1>" + "Please Relogin Again !!! " + "</h1> <br>");
			request.getRequestDispatcher("index.html").include(request, response);

		}

	}

}
