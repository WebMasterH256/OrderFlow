package com.example.orderflow.compartilhado.erro;

public class TransacaoInvalidaException extends RegraDeNegocioException{
	public TransacaoInvalidaException(String message) {
		super(message);
	}
	
	public TransacaoInvalidaException(String message, Throwable cause) {
		super(message, cause);
	}
}
