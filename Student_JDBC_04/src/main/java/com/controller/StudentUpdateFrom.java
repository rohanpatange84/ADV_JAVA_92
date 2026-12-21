package com.controller;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.dao.StudentDAO;
import com.model.Student;

/**
 * Servlet implementation class StudentUpdateFrom
 */
@WebServlet("/updatefrom")
public class StudentUpdateFrom extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private static StudentDAO dao;

	@Override
	public void init() throws ServletException {

		dao = new StudentDAO();

	}

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public StudentUpdateFrom() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		PrintWriter out = response.getWriter();

//		Id: <input type="text" name="id"> <br><br>
//		New_Name: <input type="text" name="name"> <br><br>
//		New_Marks: <input type="text" name="marks"> <br><br>
//		
		int id = Integer.parseInt(request.getParameter("id"));

		Student student = dao.getStudentById(id);

		System.out.println(student);
		
		out.print("<head>");
		out.print("<link rel='stylesheet' href='./css/form.css'>");
		out.print("</head>");
		
		
		out.print("<h1> Update Student </h1>");
		out.print("<br>");
		out.print("<form action='update' method='get'>");
		out.print(" <label for='studentId'>Student ID:</label>");
		out.print("<input type='text' name='id' value='" + student.getId() + "' readonly >");
		out.print("<br>");
		out.print(" <label for='studentName'>Student Name:</label>");
		out.print("<input type='text' name='name' value='" + student.getName() + "'>");
		out.print("<br>");
		out.print(" <label for='studentMarks'>Student Marks:</label>");
		out.print("<input type='text' name='marks' value='" + student.getMarks() + "'>");
		out.print("<br>");
		out.print("<input type='submit' value='UPDATE'>");
		out.print("</form>");

	}

}
