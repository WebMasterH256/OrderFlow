package com.example.orderflow.produto;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "produto")
@Getter @NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Produto {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private String sku;
	private String nome;
	
	@Column(name = "preco_centavos")
	private long precoCentavos;
	
	public Produto(String sku, String nome, long precoCentavos) {
		this.sku = sku;
		this.precoCentavos = precoCentavos;
		this.nome = nome;
	}
	
}
