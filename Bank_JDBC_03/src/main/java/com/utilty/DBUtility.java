package com.utilty;

import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;

public class DBUtility {
	private static String url;
	private static String driverClass;
	private static String username;
	private static String password;
	private static volatile boolean tablesInitialized = false;

	static {
		try (FileInputStream fileInputStream = new FileInputStream(
				"D:\\ASSINGMENT\\ADV-JAVA-92\\Bank_JDBC_03\\db.properties")) {

			Properties properties = new Properties();
			properties.load(fileInputStream);
			url = properties.getProperty("db.url");
			driverClass = properties.getProperty("db.driver_class");
			username = properties.getProperty("db.username");
			password = properties.getProperty("db.password");

		} catch (Exception e) {
			System.err.println("Error loading db.properties: " + e);
		}
	}

	public static Connection getDBConnection() {
		Connection con = null;
		try {
			Class.forName(driverClass);
			con = DriverManager.getConnection(url, username, password);
			if (!tablesInitialized && con != null) {
				ensureTablesExist(con);
			}
		} catch (ClassNotFoundException | SQLException e) {
			System.err.println("Database connection error: " + e);
		}
		return con;
	}

	private static synchronized void ensureTablesExist(Connection con) throws SQLException {
		if (tablesInitialized) {
			return;
		}
		String createAccounts = "CREATE TABLE IF NOT EXISTS bank_accounts ("
				+ "account_number INT PRIMARY KEY, "
				+ "full_name VARCHAR(100) NOT NULL, "
				+ "email VARCHAR(100) NOT NULL, "
				+ "password VARCHAR(100) NOT NULL, "
				+ "balance DOUBLE NOT NULL DEFAULT 0.0)";
		String createTransactions = "CREATE TABLE IF NOT EXISTS bank_transactions ("
				+ "id INT AUTO_INCREMENT PRIMARY KEY, "
				+ "sender_account INT NOT NULL, "
				+ "receiver_account INT NOT NULL, "
				+ "amount DOUBLE NOT NULL, "
				+ "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, "
				+ "FOREIGN KEY (sender_account) REFERENCES bank_accounts(account_number), "
				+ "FOREIGN KEY (receiver_account) REFERENCES bank_accounts(account_number))";
		try (Statement st = con.createStatement()) {
			st.execute(createAccounts);
			st.execute(createTransactions);
			tablesInitialized = true;
		}
	}
}
