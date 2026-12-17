package com.model;

public class Account {
	private int accountNumber;
	private String fullName;
	private String email;
	private String password;
	private double balance;

	public Account() {
	}

	public Account(int accountNumber, String fullName, String email, String password, double balance) {
		this.accountNumber = accountNumber;
		this.fullName = fullName;
		this.email = email;
		this.password = password;
		this.balance = balance;
	}

	public int getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(int accountNumber) {
		this.accountNumber = accountNumber;
	}

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}
}
