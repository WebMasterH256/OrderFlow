package dev.webmasterh256.orderflow.pedido;

import dev.webmasterh256.orderflow.compartilhado.erro.TransicaoInvalidaException;
import dev.webmasterh256.orderflow.compartilhado.erro.RecursoNaoEncontradoException;
import dev.webmasterh256.orderflow.compartilhado.erro.RegraDeNegocioException;
import dev.webmasterh256.orderflow.pedido.dto.CriarPedidoRequest;
import dev.webmasterh256.orderflow.produto.Produto;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "pedido")
@Getter @NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Pedido {
	
	@Id
	private UUID id;
	
	@Enumerated(EnumType.STRING)
	private StatusPedido status;

	@CreationTimestamp
	@Column(name = "criado_em", nullable = false, updatable = false)
	private OffsetDateTime dataCriacao;

	@Column(name = "total_centavos")
	private long totalCentavos;
	
	@OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<ItemPedido> itens = new ArrayList<>();
	
	@Version
	private Long versao;
	
	
	public static Pedido criar() {
		Pedido p = new Pedido();
		p.id = UUID.randomUUID();
		p.status = StatusPedido.CRIADO;
		return p;
	}
	public static Pedido criar(CriarPedidoRequest req) {
		Pedido p = criar();
		for (var entry : req.produtos().entrySet()) {
			p.adicionarItem(entry.getKey(), entry.getValue());
		}
		return p;
	}
	
	public void adicionarItem(Produto produto, int quantidade) {
		validarItensAlteraveis();
		if (!produto.isAtivo()) {
			throw new RegraDeNegocioException("Não é possível adicionar um produto inativo ao pedido");
		}
		var item = new ItemPedido(this, produto, quantidade);
		itens.add(item);
		totalCentavos += item.subtotal();
	}

	public void alterarQuantidadeItem(ItemPedido item, int quantidade) {
		validarItensAlteraveis();
		if (!itens.contains(item)) {
			throw new RecursoNaoEncontradoException("O item não pertence a este pedido");
		}
		long subtotalAnterior = item.subtotal();
		item.alterarQuantidade(quantidade);
		totalCentavos += item.subtotal() - subtotalAnterior;
	}

	public void removerItem(ItemPedido item) {
		validarItensAlteraveis();
		if (!itens.remove(item)) {
			throw new RecursoNaoEncontradoException("O item não pertence a este pedido");
		}
		totalCentavos -= item.subtotal();
	}
	
	private void validarItensAlteraveis() {
		if (status != StatusPedido.CRIADO) {
			throw new RegraDeNegocioException("Itens só podem ser alterados em pedidos com status CRIADO");
		}
	}

	
	private void transitarPara(StatusPedido destino) {
		if (!status.podeIrPara(destino)) {
			throw new TransicaoInvalidaException("Não é possível ir de " + status + " para " + destino);
		}
		this.status = destino;
	}
	
	public void mudarStatus(StatusPedido novoStatus) { transitarPara(novoStatus); }
	
	public void cancelar() { transitarPara(StatusPedido.CANCELADO); }
}
