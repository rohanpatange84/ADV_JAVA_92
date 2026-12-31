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

@WebServlet("/updatefrom")
public class StudentUpdateFrom extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private static StudentDAO dao;

	@Override
	public void init() throws ServletException {

		dao = new StudentDAO();

	}

	public StudentUpdateFrom() {

	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		try {

			int id = Integer.parseInt(request.getParameter("id"));

			Student student = dao.getStudentById(id);

			request.setAttribute("stud", student);

			request.getRequestDispatcher("update.jsp").forward(request, response);

		} catch (Exception e) {

			request.setAttribute("exception", e);

			request.getRequestDispatcher("error.jsp").forward(request, response);
		}

	}

}
