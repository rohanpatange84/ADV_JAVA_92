package p1;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
    public LoginServlet() {
       
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		
		out.print("<h1>");
		out.print("<a href='login'>" + "LOGIN &nbsp&nbsp&nbsp" + "</a>");
		
		out.print("</h1>");
		
		out.print("<h1>" + "Enter username and password" +""+ " </h1>");

		
		out.print("<form action=\"cart\" method=\"get\">\r\n"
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
