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
import javax.xml.ws.spi.http.HttpContext;

@WebServlet("/first")
public class FirstServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public FirstServlet() {

	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("text/html");

		PrintWriter out = response.getWriter();
		ServletContext context = getServletContext();
		
		String user="Rohan";
		String password="7666";
		
		
		
		context.setAttribute("user", user);
		context.setAttribute("password", password);

		ArrayList<String> item = new ArrayList<>();

		String it1 = request.getParameter("vehicle1");
		String it2 = request.getParameter("vehicle2");
		String it3 = request.getParameter("vehicle3");

		if (it1 != null) {
			item.add(it1);

		}
		if (it2 != null) {
			item.add(it2);

		}

		if (it3 != null) {
			item.add(it3);

		}

		

		context.setAttribute("product", item);

		out.print("<h1>");
		out.print("<a href='second'>" + "NEXT" + "</a>");
		out.print("</h1>");
		
		if(user.equals("Rohan") && password.equals("7666")) {
			
			out.print("<form action=\"second\" method=\"get\">\r\n"
					+ "\r\n"
					+ "		Name : <input type=\"text\" name=\"name\"> <br> \r\n"
					+ "		\r\n"
					+ "		Password : <input type=\"tel\" name=\"password\"> <br>\r\n"
					+ "		\r\n"
					+ "					<input type=\"submit\" value=\"OK\">\r\n"
					+ "\r\n"
					+ "	</form>");
			
		}

	}

}
