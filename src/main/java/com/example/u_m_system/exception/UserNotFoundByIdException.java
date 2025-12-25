package com.example.u_m_system.exception;

public class UserNotFoundByIdException extends RuntimeException{
	
	private final String message;
	
	public String getMessage() {
		return message;
	}

	public UserNotFoundByIdException(String message) {
		super();
		this.message = message;
	}

}
