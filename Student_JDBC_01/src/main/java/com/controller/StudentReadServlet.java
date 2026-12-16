package com.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.dao.StudentDAO;
import com.model.Student;

@WebServlet("/read")
public class StudentReadServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public StudentReadServlet() {
		super();
		// TODO Auto-generated constructor stub
	}

	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		resp.setContentType("text/html");

		PrintWriter out = resp.getWriter();

		StudentDAO dao = new StudentDAO();

		List<Student> list = dao.readStudent();
		Student s1 = new Student();

		String str1 = String.format("%-5s %-10s %-5s", "ID", "NAME", "MARKS");
		out.print("<h1>"+str1+"</h1>");
		out.print("<h1>---------------------------</h1>");
		
		for (int i = 0; i < list.size(); i++) {
			
			s1 = list.get(i);
			
			String str = String.format("%-5d %-10s %-5f", s1.getId(), s1.getName(), s1.getMarks());
			out.print("<h1>"+str+"</h1>");


		}
		

	}

}
