package com.example.orderflow.produto;

import com.example.orderflow.compartilhado.erro.RegraDeNegocioException;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.OffsetDateTime;

@Entity
@Table(name = "produto")
@Getter @NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Produto {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private String sku;
	private String nome;

	@CreationTimestamp
	@Column(name = "criado_em", nullable = false, updatable = false)
	private OffsetDateTime dataCriacao;

	private boolean ativo;
	
	@Column(name = "preco_centavos")
	private long precoCentavos;
	
	public Produto(String sku, String nome, long precoCentavos, boolean ativo) {
		this.sku = sku;
		this.precoCentavos = precoCentavos;
		this.nome = nome;
		this.ativo = ativo;
	}
	
	public void atualizarPreco(long novoPreco) {
		if (novoPreco <= 0) throw new RegraDeNegocioException("O novo preço deve ser maior que 0");
		this.precoCentavos = novoPreco;
	}
	
	public void atualizarNome(String novoNome) {
		this.nome = novoNome;
	}
	
	public void ativar() {
		this.ativo = true;
	}
	
	public void desativar() {
		this.ativo = false;
	}
	
}
