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
//@WebServlet(urlPatterns = {"/","/read"})
public class StudentReadServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static StudentDAO dao;

	@Override
	public void init() throws ServletException {

		dao = new StudentDAO();

	}

	public StudentReadServlet() {
		super();
		// TODO Auto-generated constructor stub
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse responce)
			throws ServletException, IOException {

		responce.setContentType("text/html");
		PrintWriter out = responce.getWriter();

		List<Student> list = dao.readStudent();

		request.setAttribute("studlist", list);

		request.getRequestDispatcher("read.jsp").forward(request, responce);

	}

}
