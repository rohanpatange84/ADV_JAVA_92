package com.controller;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.dao.BankDAO;
import com.dao.BankDAOFactory;
import com.model.Account;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		resp.setContentType("text/html");
		PrintWriter out = resp.getWriter();

		try {
			int accountNumber = Integer.parseInt(req.getParameter("accountNumber").trim());
			String password = req.getParameter("password").trim();

			BankDAO dao = BankDAOFactory.getBankDAO();
			Account account = dao.login(accountNumber, password);

			if (account != null) {
				HttpSession session = req.getSession(true);
				session.setAttribute("accountNumber", account.getAccountNumber());
				session.setAttribute("fullName", account.getFullName());
				resp.sendRedirect("dashboard");
			} else {
				out.print("<h3>Invalid account number or password.</h3><a href='login.html'>Try Again</a>");
			}
		} catch (NumberFormatException e) {
			out.print("<h3>Invalid account number format.</h3><a href='login.html'>Try Again</a>");
		}
	}
}
