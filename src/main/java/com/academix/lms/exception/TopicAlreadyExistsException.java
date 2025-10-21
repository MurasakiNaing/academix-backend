package com.academix.lms.exception;

public class TopicAlreadyExistsException extends ConflictException {

	private static final long serialVersionUID = 1L;

	public TopicAlreadyExistsException() {
		super();
	}

	public TopicAlreadyExistsException(String message) {
		super(message);
	}
	
	

}
