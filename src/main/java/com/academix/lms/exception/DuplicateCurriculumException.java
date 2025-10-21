package com.academix.lms.exception;

public class DuplicateCurriculumException extends ConflictException {

	private static final long serialVersionUID = 1L;

	public DuplicateCurriculumException() {
		super();
	}

	public DuplicateCurriculumException(String message) {
		super(message);
	}
	
	

}
