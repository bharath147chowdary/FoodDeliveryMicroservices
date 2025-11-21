package com.FoodDelivery.userservice.Dtos;

import org.springframework.http.HttpStatus;

public class FailureDto {
	
	private String message;
	private HttpStatus statusCode;
	private String details;
	public FailureDto(String message, HttpStatus statusCode, String details) {
		super();
		this.message = message;
		this.statusCode = statusCode;
		this.details = details;
	}
	
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public HttpStatus getStatusCode() {
		return statusCode;
	}
	public void setStatusCode(HttpStatus statusCode) {
		this.statusCode = statusCode;
	}
	public String getDetails() {
		return details;
	}
	public void setDetails(String details) {
		this.details = details;
	}
	@Override
	public String toString() {
		return "FailureDto [message=" + message + ", statusCode=" + statusCode + ", details=" + details + "]";
	}
	
	

}
