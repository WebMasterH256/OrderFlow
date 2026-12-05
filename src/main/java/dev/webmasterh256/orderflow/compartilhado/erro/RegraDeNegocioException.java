package dev.webmasterh256.orderflow.compartilhado.erro;


public class RegraDeNegocioException extends RuntimeException {
	public RegraDeNegocioException(String message) {
		super(message);
	}
	
	public RegraDeNegocioException(String message, Throwable cause) {
		super(message, cause);
	}
}
