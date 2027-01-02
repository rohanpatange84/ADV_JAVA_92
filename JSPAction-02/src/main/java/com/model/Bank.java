package com.model;

public class Bank {
	private long accountNo;
	private String name;
	private double balance;
	
	public Bank() {
		// TODO Auto-generated constructor stub
	}

	public Bank(long accountNo, String name, double balance) {
		super();
		this.accountNo = accountNo;
		this.name = name;
		this.balance = balance;
	}

	public long getAccountNo() {
		return accountNo;
	}

	public void setAccountNo(long accountNo) {
		this.accountNo = accountNo;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

	@Override
	public String toString() {
		return "Bank [accountNo=" + accountNo + ", name=" + name + ", balance=" + balance + "]";
	}
	
	
	
	

}
