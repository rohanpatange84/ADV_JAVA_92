package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.exception.BankDAOException;
import com.model.Account;
import com.model.Transaction;
import com.utilty.DBUtility;

public class BankDAOImpl implements BankDAO {

	@Override
	public int createAccount(Account account) {
		String sql = "INSERT INTO bank_accounts (account_number, full_name, email, password, balance) VALUES (?, ?, ?, ?, ?)";
		try (Connection con = DBUtility.getDBConnection();
				PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, account.getAccountNumber());
			ps.setString(2, account.getFullName());
			ps.setString(3, account.getEmail());
			ps.setString(4, account.getPassword());
			ps.setDouble(5, account.getBalance());
			return ps.executeUpdate();
		} catch (SQLException e) {
			throw new BankDAOException("Failed to create account: " + e.getMessage(), e);
		}
	}

	@Override
	public Account login(int accountNumber, String password) {
		String sql = "SELECT account_number, full_name, email, password, balance FROM bank_accounts WHERE account_number = ? AND password = ?";
		try (Connection con = DBUtility.getDBConnection();
				PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, accountNumber);
			ps.setString(2, password);
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					return mapAccount(rs);
				}
			}
		} catch (SQLException e) {
			throw new BankDAOException("Login query failed: " + e.getMessage(), e);
		}
		return null;
	}

	@Override
	public Account getAccountByNumber(int accountNumber) {
		String sql = "SELECT account_number, full_name, email, password, balance FROM bank_accounts WHERE account_number = ?";
		try (Connection con = DBUtility.getDBConnection();
				PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, accountNumber);
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					return mapAccount(rs);
				}
			}
		} catch (SQLException e) {
			throw new BankDAOException("Failed to fetch account: " + e.getMessage(), e);
		}
		return null;
	}

	@Override
	public boolean transferMoney(int senderAccount, int receiverAccount, double amount) {
		if (amount <= 0 || senderAccount == receiverAccount) {
			return false;
		}

		Connection con = null;
		try {
			con = DBUtility.getDBConnection();
			con.setAutoCommit(false);

			// 1. Check sender balance
			String checkSenderSql = "SELECT balance FROM bank_accounts WHERE account_number = ? FOR UPDATE";
			double senderBalance;
			try (PreparedStatement ps = con.prepareStatement(checkSenderSql)) {
				ps.setInt(1, senderAccount);
				try (ResultSet rs = ps.executeQuery()) {
					if (!rs.next()) {
						con.rollback();
						return false;
					}
					senderBalance = rs.getDouble("balance");
				}
			}

			if (senderBalance < amount) {
				con.rollback();
				return false;
			}

			// 2. Check receiver exists
			String checkReceiverSql = "SELECT account_number FROM bank_accounts WHERE account_number = ? FOR UPDATE";
			try (PreparedStatement ps = con.prepareStatement(checkReceiverSql)) {
				ps.setInt(1, receiverAccount);
				try (ResultSet rs = ps.executeQuery()) {
					if (!rs.next()) {
						con.rollback();
						return false;
					}
				}
			}

			// 3. Deduct from sender
			String debitSql = "UPDATE bank_accounts SET balance = balance - ? WHERE account_number = ?";
			try (PreparedStatement ps = con.prepareStatement(debitSql)) {
				ps.setDouble(1, amount);
				ps.setInt(2, senderAccount);
				ps.executeUpdate();
			}

			// 4. Credit to receiver
			String creditSql = "UPDATE bank_accounts SET balance = balance + ? WHERE account_number = ?";
			try (PreparedStatement ps = con.prepareStatement(creditSql)) {
				ps.setDouble(1, amount);
				ps.setInt(2, receiverAccount);
				ps.executeUpdate();
			}

			// 5. Record transaction
			String txSql = "INSERT INTO bank_transactions (sender_account, receiver_account, amount) VALUES (?, ?, ?)";
			try (PreparedStatement ps = con.prepareStatement(txSql)) {
				ps.setInt(1, senderAccount);
				ps.setInt(2, receiverAccount);
				ps.setDouble(3, amount);
				ps.executeUpdate();
			}

			con.commit();
			return true;

		} catch (SQLException e) {
			if (con != null) {
				try {
					con.rollback();
				} catch (SQLException ex) {
					System.err.println("Rollback failed: " + ex);
				}
			}
			throw new BankDAOException("Money transfer failed: " + e.getMessage(), e);
		} finally {
			if (con != null) {
				try {
					con.setAutoCommit(true);
					con.close();
				} catch (SQLException e) {
					System.err.println("Close failed: " + e);
				}
			}
		}
	}

	@Override
	public List<Transaction> getTransactions(int accountNumber) {
		List<Transaction> list = new ArrayList<>();
		String sql = "SELECT id, sender_account, receiver_account, amount, created_at FROM bank_transactions "
				+ "WHERE sender_account = ? OR receiver_account = ? ORDER BY created_at DESC LIMIT 10";
		try (Connection con = DBUtility.getDBConnection();
				PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, accountNumber);
			ps.setInt(2, accountNumber);
			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					Transaction tx = new Transaction(
							rs.getInt("id"),
							rs.getInt("sender_account"),
							rs.getInt("receiver_account"),
							rs.getDouble("amount"),
							rs.getTimestamp("created_at"));
					list.add(tx);
				}
			}
		} catch (SQLException e) {
			throw new BankDAOException("Failed to fetch transactions: " + e.getMessage(), e);
		}
		return list;
	}

	private Account mapAccount(ResultSet rs) throws SQLException {
		return new Account(
				rs.getInt("account_number"),
				rs.getString("full_name"),
				rs.getString("email"),
				rs.getString("password"),
				rs.getDouble("balance"));
	}
}
