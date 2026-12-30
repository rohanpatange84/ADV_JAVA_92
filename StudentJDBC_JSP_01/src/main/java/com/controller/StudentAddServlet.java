package com.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Date;
import java.time.LocalDate;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.dao.StudentDAO;
import com.model.Student;

/**
 * Servlet implementation class StudentAddServlet
 */
@WebServlet("/save")
public class StudentAddServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static StudentDAO dao;

	@Override
	public void init() throws ServletException {

		dao = new StudentDAO();

	}

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public StudentAddServlet() {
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
		double marks = Double.parseDouble(req.getParameter("marks"));
		LocalDate date = LocalDate.parse(req.getParameter("date").trim());
		
		

		Student s1 = new Student(id, name, marks,date);

		int res = dao.addStudent(s1);

		if (res > 0) {
			out.print("<h1>SUCESS...</h1>");
			RequestDispatcher rd = req.getRequestDispatcher("/read");
			rd.forward(req, resp);

		} else {
			out.print("<h1>FAIL...</h1>");
		}

	}

}
