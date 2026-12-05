package dev.webmasterh256.orderflow.estoque;

import dev.webmasterh256.orderflow.produto.Produto;
import jakarta.persistence.*;
import lombok.*;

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
