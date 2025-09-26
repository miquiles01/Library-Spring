package com.biblioteca.milkshakespeare_sb.service.exception;

public class ResourceNotFound extends RuntimeException{
	private static final long serialVersionUID = 1L;
	
	public ResourceNotFound(String message) {
		super(message);
	}
}
