package com.example.orderflow.compartilhado.erro;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class RecursoNaoEncontradoException extends RegraDeNegocioException {
	public RecursoNaoEncontradoException(String message) {
		super(message);
	}
	
	public RecursoNaoEncontradoException(String message, Throwable cause) {
		super(message, cause);
	}
}
