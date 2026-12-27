package p1;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/second")
public class SecondServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
   
    public SecondServlet() {
       
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		response.setContentType("text/html");
	    PrintWriter out=	response.getWriter();
	    
	    ArrayList<String> friends = (ArrayList<String>) request.getAttribute("buddy");
	    
	    for(int i=0;i<friends.size();i++) {
	    	
	    	out.print("<h1>"+friends.get(i)+"</h1>");
	    }
	}

}
