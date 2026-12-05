package dev.webmasterh256.orderflow.compartilhado.erro;


public class RecursoNaoEncontradoException extends RegraDeNegocioException {
	public RecursoNaoEncontradoException(String message) {
		super(message);
	}
	
	public RecursoNaoEncontradoException(String message, Throwable cause) {
		super(message, cause);
	}
}
