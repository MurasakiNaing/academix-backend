package com.academix.lms.exception;

public class TeacherPeriodOverlappedException extends ConflictException {

	private static final long serialVersionUID = 1L;

	public TeacherPeriodOverlappedException() {
		super();
	}

	public TeacherPeriodOverlappedException(String message) {
		super(message);
	}

}
