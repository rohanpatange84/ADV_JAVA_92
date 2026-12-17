package com.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.dao.BankDAO;
import com.dao.BankDAOFactory;

@WebServlet("/transfer")
public class TransferMoneyServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		HttpSession session = req.getSession(false);
		if (session == null || session.getAttribute("accountNumber") == null) {
			resp.sendRedirect("login.html");
			return;
		}

		int senderAccount = (int) session.getAttribute("accountNumber");
		try {
			int receiverAccount = Integer.parseInt(req.getParameter("receiverAccount").trim());
			double amount = Double.parseDouble(req.getParameter("amount").trim());

			BankDAO dao = BankDAOFactory.getBankDAO();
			boolean success = dao.transferMoney(senderAccount, receiverAccount, amount);

			if (success) {
				resp.sendRedirect("dashboard?msg=Transfer+successful!");
			} else {
				resp.sendRedirect("dashboard?err=Transfer+failed.+Check+balance+or+recipient+account.");
			}
		} catch (Exception e) {
			resp.sendRedirect("dashboard?err=Invalid+transfer+request.");
		}
	}
}
