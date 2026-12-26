package p1;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/first")
public class FirstServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public FirstServlet() {

	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		HttpSession session = request.getSession();

		Integer accessCount;

		if (session.getAttribute("accessCount") != null) {
			session.setAttribute("accessCount", (Integer) session.getAttribute("accessCount") + 1);
		} else {
			session.setAttribute("accessCount", 1);
		}
		out.print("COUNT  :  <h1>" + (Integer) session.getAttribute("accessCount") + "</h1> <br>");
		out.print("SESSION ID: <h1>" + session.getId() + "</h1>");
		out.print("SESSION Time: <h1>" + session.getCreationTime() + "</h1>");
		out.print("SESSION Start Time: <h1>" + new Date(session.getCreationTime()) + "</h1>");

		out.print("GET LAST ACCESS Time:  <h1>" + new Date(session.getLastAccessedTime()) + "</h1> <br>");

		out.print("MAX Time:  <h1>" + session.getMaxInactiveInterval() + "</h1> <br>");

		session.setMaxInactiveInterval(60);

		out.print("<h1>");
		out.print("<a href='" + request.getRequestURI() + "'>" + "REFRESH" + "</a>");
		out.print("<h1>");
	}

}
