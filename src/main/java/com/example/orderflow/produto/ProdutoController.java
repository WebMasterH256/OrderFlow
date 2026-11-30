package com.example.orderflow.produto;

import com.example.orderflow.produto.dto.CriarProdutoRequest;
import com.example.orderflow.produto.dto.ProdutoResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/produtos")
public class ProdutoController 
{
	@Autowired
	private final ProdutoService prodServive;
	
	public ProdutoController(ProdutoService prodServive) {
		this.prodServive = prodServive;
	}
	
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public ProdutoResponse criar ( @Valid @RequestBody CriarProdutoRequest req ) 
	{
		var p = prodServive.criar(req);
		return new ProdutoResponse(
			 p.getId(), p.getSku(), p.getNome(), p.getPrecoCentavos() 
		);
	}
	
}
