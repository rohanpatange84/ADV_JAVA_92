package com.controller;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.dao.StudentDAO;
import com.dao.StudentDAOImpl;
import com.model.Student;

/**
 * Servlet implementation class StudentAddServlet
 */
@WebServlet("/save")
public class StudentAddServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public StudentAddServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		resp.setContentType("text/html");
		
		PrintWriter out = resp.getWriter();
		
		String id = req.getParameter("id");
		String name = req.getParameter("name");
		String marks = req.getParameter("marks");
		
		int id1=Integer.parseInt(id);
		String name1 =name;
		double marks1=Double.parseDouble(marks);
		
		out.print("<h1>"+id+"</h1>");
		out.print("<h1>"+name+"</h1>");
		out.print("<h1>"+marks+"</h1>");
		
		
		Student s1 = new Student(id1,name1,marks1);
		
		StudentDAO dao = new StudentDAOImpl();
		  
		dao.addStudent(s1);
		
		
		
		
		
		
	}

}
