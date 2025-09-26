package com.biblioteca.milkshakespeare_sb.service.exception;

public class NotFound {

	public static void notFound(Object id) {
		throw new ResourceNotFound("Book not found for id " + id);
	}
}
