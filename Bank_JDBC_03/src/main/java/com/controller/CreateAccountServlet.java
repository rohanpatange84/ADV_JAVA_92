package com.controller;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.dao.BankDAO;
import com.dao.BankDAOFactory;
import com.exception.BankDAOException;
import com.model.Account;

@WebServlet("/create-account")
public class CreateAccountServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		resp.setContentType("text/html");
		PrintWriter out = resp.getWriter();

		try {
			int accountNumber = Integer.parseInt(req.getParameter("accountNumber").trim());
			String fullName = req.getParameter("fullName").trim();
			String email = req.getParameter("email").trim();
			String password = req.getParameter("password").trim();
			double balance = Double.parseDouble(req.getParameter("balance").trim());

			if (balance < 0) {
				out.print("<h3>Initial balance cannot be negative.</h3><a href='register.html'>Try Again</a>");
				return;
			}

			Account account = new Account(accountNumber, fullName, email, password, balance);
			BankDAO dao = BankDAOFactory.getBankDAO();
			int res = dao.createAccount(account);

			if (res > 0) {
				resp.sendRedirect("login.html?msg=Account+created+successfully.+Please+login.");
			} else {
				out.print("<h3>Failed to create account.</h3><a href='register.html'>Try Again</a>");
			}
		} catch (NumberFormatException e) {
			out.print("<h3>Invalid number format.</h3><a href='register.html'>Try Again</a>");
		} catch (BankDAOException e) {
			out.print("<h3>Error: " + e.getMessage() + "</h3><a href='register.html'>Try Again</a>");
		}
	}
}
