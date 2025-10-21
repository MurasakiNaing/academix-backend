package com.academix.lms.exception;

public class ActiveEnrolledClassExistException extends ConflictException {

	private static final long serialVersionUID = 1L;

	public ActiveEnrolledClassExistException() {
		super();
	}

	public ActiveEnrolledClassExistException(String message) {
		super(message);
	}

}
