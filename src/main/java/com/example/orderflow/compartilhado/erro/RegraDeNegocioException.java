package com.example.orderflow.compartilhado.erro;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.UNPROCESSABLE_CONTENT)
public class RegraDeNegocioException extends RuntimeException {
	public RegraDeNegocioException(String message) {
		super(message);
	}
	
	public RegraDeNegocioException(String message, Throwable cause) {
		super(message, cause);
	}
}
