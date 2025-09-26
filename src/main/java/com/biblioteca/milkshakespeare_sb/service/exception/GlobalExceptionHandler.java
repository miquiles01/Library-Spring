package com.biblioteca.milkshakespeare_sb.service.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(AcessException.class)
	public ResponseEntity<String> handleAcessException(AcessException e){
		return ResponseEntity.status(HttpStatus.FORBIDDEN).body(e.getMessage());
	}
	
	
	@ExceptionHandler(ResourceNotFound.class)
	public ResponseEntity<String> NotFoundExceptionHandler(ResourceNotFound e){
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
	}
}
