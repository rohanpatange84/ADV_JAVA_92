package com.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.dao.BankDAO;
import com.dao.BankDAOFactory;
import com.model.Account;
import com.model.Transaction;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		HttpSession session = req.getSession(false);
		if (session == null || session.getAttribute("accountNumber") == null) {
			resp.sendRedirect("login.html");
			return;
		}

		int accountNumber = (int) session.getAttribute("accountNumber");
		BankDAO dao = BankDAOFactory.getBankDAO();
		Account account = dao.getAccountByNumber(accountNumber);

		if (account == null) {
			session.invalidate();
			resp.sendRedirect("login.html");
			return;
		}

		List<Transaction> transactions = dao.getTransactions(accountNumber);

		resp.setContentType("text/html");
		PrintWriter out = resp.getWriter();

		String msg = req.getParameter("msg");
		String err = req.getParameter("err");

		out.println("<!DOCTYPE html><html><head><meta charset='UTF-8'>");
		out.println("<title>Bank Dashboard</title>");
		out.println("<style>");
		out.println("body { font-family: Arial, sans-serif; max-width: 800px; margin: 40px auto; padding: 0 20px; background: #f4f6f9; }");
		out.println(".card { background: #fff; padding: 20px; border-radius: 8px; box-shadow: 0 2px 6px rgba(0,0,0,0.1); margin-bottom: 20px; }");
		out.println(".header { display: flex; justify-content: space-between; align-items: center; }");
		out.println(".btn { padding: 8px 16px; background: #007bff; color: #fff; text-decoration: none; border: none; border-radius: 4px; cursor: pointer; }");
		out.println(".btn-danger { background: #dc3545; }");
		out.println("input { padding: 8px; margin: 6px 0; width: 100%; box-sizing: border-box; }");
		out.println("table { width: 100%; border-collapse: collapse; margin-top: 10px; }");
		out.println("th, td { border: 1px solid #ddd; padding: 8px; text-align: left; }");
		out.println("th { background: #f0f0f0; }");
		out.println(".msg { color: green; font-weight: bold; }");
		out.println(".err { color: red; font-weight: bold; }");
		out.println("</style></head><body>");

		out.println("<div class='card header'>");
		out.println("<div><h2>Welcome, " + account.getFullName() + "</h2>");
		out.println("<p>Account #: <strong>" + account.getAccountNumber() + "</strong> | Balance: <strong>$" + String.format("%.2f", account.getBalance()) + "</strong></p></div>");
		out.println("<a href='logout' class='btn btn-danger'>Logout</a>");
		out.println("</div>");

		if (msg != null) {
			out.println("<p class='msg'>" + msg + "</p>");
		}
		if (err != null) {
			out.println("<p class='err'>" + err + "</p>");
		}

		out.println("<div class='card'>");
		out.println("<h3>Send Money</h3>");
		out.println("<form action='transfer' method='post'>");
		out.println("<label>Recipient Account Number:</label>");
		out.println("<input type='number' name='receiverAccount' required>");
		out.println("<label>Amount ($):</label>");
		out.println("<input type='number' step='0.01' min='0.01' name='amount' required>");
		out.println("<button type='submit' class='btn'>Send Money</button>");
		out.println("</form></div>");

		out.println("<div class='card'>");
		out.println("<h3>Recent Transactions</h3>");
		if (transactions.isEmpty()) {
			out.println("<p>No transactions yet.</p>");
		} else {
			out.println("<table><tr><th>ID</th><th>Type</th><th>Other Account</th><th>Amount</th><th>Date</th></tr>");
			for (Transaction tx : transactions) {
				boolean isSent = tx.getSenderAccount() == accountNumber;
				String type = isSent ? "Sent" : "Received";
				int otherAcc = isSent ? tx.getReceiverAccount() : tx.getSenderAccount();
				out.println("<tr><td>" + tx.getId() + "</td><td>" + type + "</td><td>" + otherAcc + "</td><td>$"
						+ String.format("%.2f", tx.getAmount()) + "</td><td>" + tx.getCreatedAt() + "</td></tr>");
			}
			out.println("</table>");
		}
		out.println("</div></body></html>");
	}
}
