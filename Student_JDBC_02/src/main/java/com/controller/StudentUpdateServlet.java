package com.controller;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.dao.StudentDAO;
import com.dao.StudentDAOFactory;
import com.model.Student;

/**
 * Servlet implementation class StudentUpdateServlet
 */
@WebServlet("/update")
public class StudentUpdateServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public StudentUpdateServlet() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		resp.setContentType("text/html");

		PrintWriter out = resp.getWriter();

		int id = Integer.parseInt(req.getParameter("id").trim());
		String name = req.getParameter("name").trim();
		double marks = Double.parseDouble(req.getParameter("marks").trim());

		Student s1 = new Student(id, name, marks);

		StudentDAO dao = StudentDAOFactory.getStudentDAO();

		int res = dao.updateStudent(s1);

		if (res > 0) {
			out.print("<h1>SUCESS...</H1>");
		} else {
			out.print("<h1>FAIL...</H1>");
		}

	}

}
