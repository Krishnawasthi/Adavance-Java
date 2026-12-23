package com.categoryproduct.relationship.response;

public class ErrorResponse {

	private String statusCode;
	private String error;
	private String message;
 
	public String getStatusCode() {
		return statusCode;
	}

	public void setStatusCode(String status) {
		this.statusCode = status;
	}

	public String getError() {
		return error;
	}

	public void setError(String error) {
		this.error = error;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	
	
}
