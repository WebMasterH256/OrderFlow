package dev.webmasterh256.orderflow.compartilhado.erro;

public class TransicaoInvalidaException extends RegraDeNegocioException{
	public TransicaoInvalidaException(String message) {
		super(message);
	}
	
	public TransicaoInvalidaException(String message, Throwable cause) {
		super(message, cause);
	}
}
