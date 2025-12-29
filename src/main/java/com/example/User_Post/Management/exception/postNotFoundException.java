package com.example.User_Post.Management.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(code= HttpStatus.NOT_FOUND)
public class postNotFoundException extends RuntimeException {

	private String message;

	public postNotFoundException(String message) {
		super();
		this.message = message;
	}
	
}
