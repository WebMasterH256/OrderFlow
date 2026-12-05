package dev.webmasterh256.orderflow.pedido;

public enum StatusPedido {
	CRIADO,
	RESERVADO,
	PAGO,
	ENVIADO,
	CANCELADO;
	
	public boolean podeIrPara(StatusPedido destino) {
		return switch (this) {
			case CRIADO    -> destino == RESERVADO || destino == CANCELADO;
			case RESERVADO -> destino == PAGO || destino == CANCELADO;
			case PAGO      -> destino == ENVIADO || destino == CANCELADO;
			case ENVIADO, CANCELADO -> false;
		};
	}
}