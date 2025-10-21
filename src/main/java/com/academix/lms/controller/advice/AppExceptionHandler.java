package com.academix.lms.controller.advice;

import java.util.HashMap;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.academix.lms.controller.response.ErrorResponse;
import com.academix.lms.exception.AppBusinessException;
import com.academix.lms.exception.ConflictException;
import com.academix.lms.exception.ResourceNotFoundException;

@RestControllerAdvice
public class AppExceptionHandler {

	@ExceptionHandler(exception = AppBusinessException.class)
	public ResponseEntity<?> handleAppBusinessException(AppBusinessException e) {
		var body = new HashMap<String, Object>();
		body.put("message", e.getMessage());
		return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleResourceNotFound(ResourceNotFoundException e) {
	    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ErrorResponse(e.getMessage()));
	}
	
	@ExceptionHandler(ConflictException.class)
	public ResponseEntity<ErrorResponse> handleConflictExceptions(ConflictException e) {
		return ResponseEntity.status(HttpStatus.CONFLICT).body(new ErrorResponse(e.getMessage()));
	}
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<String> handleException(Exception e) {
		e.printStackTrace();
	    return ResponseEntity.internalServerError().body(e.getMessage());
	}
}
