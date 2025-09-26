package com.biblioteca.milkshakespeare_sb.service.exception;

import com.biblioteca.milkshakespeare_sb.entities.enums.User;

public class Acess {
	
	public static void permission (User user, String action) {
		if(user == User.CLIENT) {
			throw new AcessException("access denied for " + action);
		}
	}
	
}
