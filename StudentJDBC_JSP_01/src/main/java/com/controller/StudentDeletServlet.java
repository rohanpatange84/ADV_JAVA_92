package com.controller;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.dao.StudentDAO;

/**
 * Servlet implementation class StudentDeletServlet
 */
@WebServlet("/delet")
public class StudentDeletServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static StudentDAO dao;

	@Override
	public void init() throws ServletException {

		dao = new StudentDAO();

	}

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public StudentDeletServlet() {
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

		String id = req.getParameter("id");

		int id1 = Integer.parseInt(id);

		

		int res = dao.deletStudent(id1);

		if (res > 0) {
			out.print("<h1>SUCESS...</h1>");
			RequestDispatcher rd = req.getRequestDispatcher("/read");
			rd.forward(req, resp);

		} else {
			out.print("<h1>FAIL...</h1>");
		}
	}

}
