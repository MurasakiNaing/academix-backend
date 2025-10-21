package com.academix.lms.exception;

public class CurriculumIsReferencedException extends ConflictException {

	private static final long serialVersionUID = 1L;

	public CurriculumIsReferencedException() {
		super();
	}

	public CurriculumIsReferencedException(String message) {
		super(message);
	}
	
	

}
