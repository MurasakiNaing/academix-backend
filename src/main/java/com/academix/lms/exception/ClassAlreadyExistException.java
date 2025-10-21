package com.academix.lms.exception;

public class ClassAlreadyExistException extends ConflictException {

	private static final long serialVersionUID = 1L;

	public ClassAlreadyExistException() {
		super();
	}

	public ClassAlreadyExistException(String message) {
		super(message);
	}

	
}
