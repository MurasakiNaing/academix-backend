package com.academix.lms.exception;

public class AppBusinessException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public AppBusinessException() {
		super();
	}

	public AppBusinessException(String message) {
		super(message);
	}

}
