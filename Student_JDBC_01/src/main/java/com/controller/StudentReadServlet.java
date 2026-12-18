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
		
		
		out.print("<head>");
		out.print("<link rel='stylesheet' href='./css/table.css'>");
		out.print("</head>");
		
		out.print("<table>");
		out.print("<tr>");
		out.print("<th>" + "ID" + "</th>");
		out.print("<th>" + "NAME" + "</th>");
		out.print("<th>" + "MARKS" + "</th>");
		out.print("</tr>");

		for (Student student : list) {
			out.print("<tr>");
			out.print("<td>" + student.getId() + "</td>");
			out.print("<td>" + student.getName() + "</td>");
			out.print("<td>" + student.getMarks() + "</td>");

			out.print("</tr>");
		}

		out.print("</table>");
		
		

	}

}
