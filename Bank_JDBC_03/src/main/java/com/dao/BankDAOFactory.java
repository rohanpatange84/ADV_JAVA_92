package com.dao;

public class BankDAOFactory {
	public static BankDAO getBankDAO() {
		return new BankDAOImpl();
	}
}
