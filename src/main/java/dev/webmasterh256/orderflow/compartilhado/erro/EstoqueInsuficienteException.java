package dev.webmasterh256.orderflow.compartilhado.erro;


public class EstoqueInsuficienteException extends RegraDeNegocioException {
	public EstoqueInsuficienteException(String message) {
		super(message);
	}
	
	public EstoqueInsuficienteException(String message, Throwable cause) {
		super(message, cause);
	}
}
