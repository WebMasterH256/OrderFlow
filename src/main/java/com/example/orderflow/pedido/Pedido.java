package com.example.orderflow.pedido;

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
	
	
	public Pedido(UUID id) {
		this.id = id;
		this.status = StatusPedido.CRIADO;
	}
	
	public void adicionarItem(Produto produto, int quantidade) {
		var item = new ItemPedido(this, produto, quantidade);
		itens.add(item);
		totalCentavos += item.subtotal();
	}
}
