package com.academix.lms.exception;

public class DuplicateUserException extends ConflictException {

	private static final long serialVersionUID = 1L;

	public DuplicateUserException(String message) {
		super(message);
	}

}
