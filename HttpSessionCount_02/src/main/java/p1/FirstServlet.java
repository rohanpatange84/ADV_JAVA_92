package p1;

import java.io.IOException;
import java.io.PrintWriter;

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

		

		if (session.getAttribute("cnt") != null) {
			session.setAttribute("cnt", (Integer) session.getAttribute("cnt") + 1);
		} else {
			session.setAttribute("cnt", 1);
		}

		out.print("<h1>" + session.getAttribute("cnt") + "</h1>");
		
		out.print("<a href='first'>"+"REFRESH"+"</a>");

	}

}
