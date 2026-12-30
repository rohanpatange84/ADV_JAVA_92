package com.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.dao.StudentDAO;
import com.model.Student;

@WebServlet("/update")
public class StudentUpdateServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static StudentDAO dao;

	@Override
	public void init() throws ServletException {

		dao = new StudentDAO();

	}

	
	public StudentUpdateServlet() {
		
	}

	
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		resp.setContentType("text/html");
		PrintWriter out = resp.getWriter();

		int id = Integer.parseInt(req.getParameter("id"));
		String name = req.getParameter("name");
		double marks = Double.parseDouble(req.getParameter("marks"));
		LocalDate date = LocalDate.parse(req.getParameter("date").trim());

		Student s1 = new Student(id, name, marks,date);

		int res = dao.updateStudent(s1);

		if (res > 0) {
			out.print("<h1>SUCESS...</h1>");
			RequestDispatcher rd = req.getRequestDispatcher("/read");
			rd.forward(req, resp);

		} else {
			out.print("<h1>FAIL...</h1>");
		}

	}

}
