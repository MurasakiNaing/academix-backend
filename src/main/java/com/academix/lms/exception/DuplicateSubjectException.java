package com.academix.lms.exception;

public class DuplicateSubjectException extends ConflictException {

	private static final long serialVersionUID = 1L;

	public DuplicateSubjectException(String message) {
		super(message);
	}

}
