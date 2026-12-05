package com.example.studentservice;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {

	/*
	 * @ExceptionHandler(StudentNotFoundException.class) public
	 * ResponseEntity<String> handleStudentNotFound( StudentNotFoundException ex) {
	 * 
	 * return ResponseEntity.status(HttpStatus.NOT_FOUND) .body(ex.getMessage()); }
	 */
	
	@ExceptionHandler(StudentNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleStudentNotFound(
	        StudentNotFoundException ex,
	        HttpServletRequest request) {

	    ErrorResponse error = new ErrorResponse();

	    error.setTimestamp(LocalDateTime.now().toString());
	    error.setStatus(HttpStatus.NOT_FOUND.value());
	    error.setError("Not Found");
	    error.setMessage(ex.getMessage());
	    error.setPath(request.getRequestURI());

	    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
	}
}
