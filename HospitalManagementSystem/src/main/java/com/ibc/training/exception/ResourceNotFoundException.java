package com.ibc.training.exception;


public class ResourceNotFoundException extends Exception {
     
	private String message;

	public ResourceNotFoundException(String message) {
		super();
		this.message = message;
	}

}
