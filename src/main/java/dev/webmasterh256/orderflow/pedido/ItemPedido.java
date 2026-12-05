package dev.webmasterh256.orderflow.pedido;

import dev.webmasterh256.orderflow.produto.Produto;
import dev.webmasterh256.orderflow.compartilhado.erro.RegraDeNegocioException;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "item_pedido")
@Getter @NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ItemPedido {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "pedido_id")
	private Pedido pedido;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "produto_id")
	private Produto produto;
	
	private int quantidade;
	
	@Column(name = "preco_unitario_centavos")
	private long precoUnitarioCentavos;
	
	public ItemPedido(Pedido pedido, Produto produto, int quantidade) {
		if (quantidade <= 0) {
			throw new RegraDeNegocioException("A quantidade deve ser maior que zero");
		}
		this.pedido = pedido;
		this.produto = produto;
		this.quantidade = quantidade;
		this.precoUnitarioCentavos = produto.getPrecoCentavos(); // congela o preço
	}
	
	void alterarQuantidade(int quantidade) {
		if (quantidade <= 0) {
			throw new RegraDeNegocioException("A quantidade deve ser maior que zero");
		}
		this.quantidade = quantidade;
	}

	public long subtotal() { return precoUnitarioCentavos * quantidade; }
}
