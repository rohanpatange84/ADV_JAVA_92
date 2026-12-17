package com.dao;

import java.util.List;

import com.model.Account;
import com.model.Transaction;

public interface BankDAO {
	int createAccount(Account account);

	Account login(int accountNumber, String password);

	Account getAccountByNumber(int accountNumber);

	boolean transferMoney(int senderAccount, int receiverAccount, double amount);

	List<Transaction> getTransactions(int accountNumber);
}
