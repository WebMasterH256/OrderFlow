package com.example.orderflow.pedido;

import com.example.orderflow.compartilhado.erro.TransacaoInvalidaException;
import com.example.orderflow.compartilhado.erro.RecursoNaoEncontradoException;
import com.example.orderflow.produto.Produto;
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
	
	
	public Pedido(List<ItemPedido> produtos) {
		this.id = UUID.randomUUID();
		this.status = StatusPedido.CRIADO;
		
		this.itens = produtos;
	}
	
	public void adicionarItem(Produto produto, int quantidade) {
		var item = new ItemPedido(this, produto, quantidade);
		itens.add(item);
		totalCentavos += item.subtotal();
	}
	
	public void alterarQuantidadeItem(ItemPedido item, int quantidade) {
		if (!itens.contains(item)) {
			throw new RecursoNaoEncontradoException("O item não pertence a este pedido");
		}
		long subtotalAnterior = item.subtotal();
		item.alterarQuantidade(quantidade);
		totalCentavos += item.subtotal() - subtotalAnterior;
	}

	public void removerItem(ItemPedido item) {
		if (!itens.remove(item)) {
			throw new RecursoNaoEncontradoException("O item não pertence a este pedido");
		}
		totalCentavos -= item.subtotal();
	}
	
	
	private void transitarPara(StatusPedido destino) {
		if (!status.podeIrPara(destino)) {
			throw new TransacaoInvalidaException("Não é possível ir de " + status + " para " + destino);
		}
		this.status = destino;
	}
	
	public void mudarStatus(StatusPedido novoStatus) { transitarPara(novoStatus); }
	
	public void cancelar() { transitarPara(StatusPedido.CANCELADO); }
}
