package com.exception;

public class BankDAOException extends RuntimeException {
	private static final long serialVersionUID = 1L;

	public BankDAOException(String message) {
		super(message);
	}

	public BankDAOException(String message, Throwable cause) {
		super(message, cause);
	}
}
