package p1;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/add")
public class AddToCartServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public AddToCartServlet() {
		super();

	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		ServletContext session = request.getServletContext();
		
		ArrayList<String> item = (ArrayList<String>) session.getAttribute("product");
		
		String it1 = request.getParameter("vehicle1");
		String it2 = request.getParameter("vehicle2");
		String it3 = request.getParameter("vehicle3");
		String it4 = request.getParameter("vehicle4");
		String it5 = request.getParameter("vehicle5");
		
		if(it1!=null){
			item.add(it1);
		}
		if(it2!=null){
			item.add(it2);
		}
		if(it3!=null){
			item.add(it3);
		}
		if(it4!=null){
			item.add(it4);
		}
		if(it5!=null){
			item.add(it5);
		}
		
		session.setAttribute("product", item);
		
		out.print("<h1>");
		out.print("<h1>" + "Add sucess" + "</h1>");
		out.print("<a href='login'>" + "LOGIN &nbsp&nbsp&nbsp" + "</a>");
		
		
		
		out.print("</h1>");
		
		
		
		
		
		

		

	}

}
