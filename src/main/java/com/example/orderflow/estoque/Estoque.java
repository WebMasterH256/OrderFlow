package com.example.orderflow.estoque;

import com.example.orderflow.produto.Produto;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "estoque")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Estoque {
	
	@Id
	private Long id;
	
	@OneToOne(fetch = FetchType.LAZY, optional = false)
	@MapsId
	@JoinColumn(name = "produto_id")
	private Produto produto;
	
	private int quantidade;
	
	@Version
	private Long versao;

}
