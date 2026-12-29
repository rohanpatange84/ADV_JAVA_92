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


@WebServlet("/cart")
public class CartServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
   
    public CartServlet() {
       
    }

	
	
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		
		String name = request.getParameter("name");

		String pass = request.getParameter("password");
		
		ServletContext session = request.getServletContext();

		out.print("<h1>" + "WELCOME To Cart" +""+ " </h1>");
		
		if (session.getAttribute("user").equals("Rohan") && session.getAttribute("pass").equals("7666")) {

			ArrayList<String> item = (ArrayList<String>) session.getAttribute("product");
			
			for(int i=0;i<item.size();i++) {
				out.print("<h1>"+item.get(i)+"<?h1>");
			}
			
			
		} else {
			out.print("<h1>" + "Invalid Password" + "</h1> <br>");
			request.getRequestDispatcher("index.html").include(request, response);
		}
		
	}

}
