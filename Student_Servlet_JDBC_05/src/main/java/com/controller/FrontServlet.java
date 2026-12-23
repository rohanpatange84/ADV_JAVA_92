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
import com.model.Student;

/**
 * Servlet implementation class FrontServlet
 */
@WebServlet("/student")
public class FrontServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private static StudentDAO dao;

	@Override
	public void init() throws ServletException {

		dao = new StudentDAO();

	}

	public FrontServlet() {
		super();

	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		// getURL
		// extract exact pattern
		// based on pattern will code
		
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		
		String ss = request.getParameter("action");
		System.out.println(ss);
		
		System.out.println("In doGet");

		StringBuffer sb = request.getRequestURL();
		
		System.out.println(sb);
	
		// http://localhost:8080/Student_Servlet_JDBC_05/read
		
		String str = "http://localhost:8080/Student_Servlet_JDBC_05";
		String endPoint = sb.substring(str.length());
		System.out.println("endPoints-->" + endPoint);
		if (ss.equals("/read") && request.getMethod().equals("GET")) {
			System.out.println("Im in DO GET");
			// response.sendRedirect("/studentapp-05/read");
			response.sendRedirect(request.getContextPath() + "/read");

			System.out.println(request.getContextPath());
		}

	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		System.out.println("In doPost");

		response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		String method = request.getMethod();

		if (method.equals("POST")) {

			int id = Integer.parseInt(request.getParameter("id").trim());
			String name = request.getParameter("name");
			double marks1 = Double.parseDouble(request.getParameter("marks").trim());

			Student s1 = new Student(id, name, marks1);

			int res = dao.addStudent(s1);

			if (res > 0) {
				out.print("<h1>SUCESS...</h1>");
				// RequestDispatcher rd = req.getRequestDispatcher("/read");
				// rd.forward(req, resp);
				response.sendRedirect(request.getContextPath() + "/read");

			} else {
				out.print("<h1>FAIL...</h1>");
			}

		}

	}

}
