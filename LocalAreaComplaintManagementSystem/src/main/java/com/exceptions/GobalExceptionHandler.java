package com.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GobalExceptionHandler {
	
	@ExceptionHandler(NoDataFoundException.class)
	public ResponseEntity<String> handleNoDataFoundException(NoDataFoundException noDataFoundException){
		return new ResponseEntity<String>(noDataFoundException.getMessage(),HttpStatus.NOT_FOUND);
	}
	
	
	

}
