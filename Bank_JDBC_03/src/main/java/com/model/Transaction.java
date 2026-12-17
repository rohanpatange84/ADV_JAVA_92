package com.model;

import java.sql.Timestamp;

public class Transaction {
	private int id;
	private int senderAccount;
	private int receiverAccount;
	private double amount;
	private Timestamp createdAt;

	public Transaction() {
	}

	public Transaction(int id, int senderAccount, int receiverAccount, double amount, Timestamp createdAt) {
		this.id = id;
		this.senderAccount = senderAccount;
		this.receiverAccount = receiverAccount;
		this.amount = amount;
		this.createdAt = createdAt;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getSenderAccount() {
		return senderAccount;
	}

	public void setSenderAccount(int senderAccount) {
		this.senderAccount = senderAccount;
	}

	public int getReceiverAccount() {
		return receiverAccount;
	}

	public void setReceiverAccount(int receiverAccount) {
		this.receiverAccount = receiverAccount;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public Timestamp getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(Timestamp createdAt) {
		this.createdAt = createdAt;
	}
}
