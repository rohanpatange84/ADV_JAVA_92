package p1;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


class Student{
	private int rollno;
	private String name;
	private double marks;
	
	public Student() {
		// TODO Auto-generated constructor stub
	}

	public Student(int rollno, String name, double marks) {
		super();
		this.rollno = rollno;
		this.name = name;
		this.marks = marks;
	}

	public int getRollno() {
		return rollno;
	}

	public void setRollno(int rollno) {
		this.rollno = rollno;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getMarks() {
		return marks;
	}

	public void setMarks(double marks) {
		this.marks = marks;
	}
	
	
	
	
	
	
}

@WebServlet("/first")
public class FirstServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
    public FirstServlet() {
        
    }


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		
		response.setContentType("text/html");
		
		PrintWriter out = response.getWriter();
		
		int rollno = Integer.parseInt(request.getParameter("rollno").trim());
		String name = request.getParameter("name").trim();
		Double marks = Double.parseDouble(request.getParameter("marks").trim());
		
		System.out.println(marks);
		
		Student s1 = new Student(rollno,name,marks);
		
		HttpSession session = request.getSession();
		
		session.setAttribute("student", s1);
		
		out.print("<h1>"+"Welcome to First_Page"+"</h1>");
		
		out.print("<h1>");
		out.print("<a href='second'>"+"SECOND_PAGE"+"</a>");
		out.print("</h1>");
		
		out.print("<h1>");
		out.print("<a href='third'>"+"THIRD_PAGE"+"</a>");
		out.print("</h1>");
		
	
		
		
	}

}
