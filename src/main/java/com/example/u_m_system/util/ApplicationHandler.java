package com.example.u_m_system.util;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.u_m_system.exception.UserNotFoundByIdException;

@RestControllerAdvice
public class ApplicationHandler {
	
	@ExceptionHandler
	public ErrorStructure handleUserNotFoundById(UserNotFoundByIdException ex) {
		
		return ErrorStructure.create(HttpStatus.NOT_FOUND.value(), 
				ex.getMessage(), "User not found by given Id");
	}

}
