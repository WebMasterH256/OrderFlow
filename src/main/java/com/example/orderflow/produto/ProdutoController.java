package com.example.orderflow.produto;

import com.example.orderflow.produto.dto.AtualizarProdutoRquest;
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
	private final ProdutoService prodService;
	
	public ProdutoController(ProdutoService prodService) {
		this.prodService = prodService;
	}
	
	
	@GetMapping("/{sku}")
	public Produto getBySku(String sku) {
		return prodService.getBySku(sku);
	}
	
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public ProdutoResponse criarProduto (@Valid @RequestBody CriarProdutoRequest req)
	{
		var p = prodService.criar(req);
		return new ProdutoResponse(
			 p.getId(), p.getSku(), p.getNome(), p.getPrecoCentavos(), p.isAtivo()
		);
	}
	
	@PutMapping("/{sku}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void atualizarBySku (@PathVariable String sku, @Valid @RequestBody AtualizarProdutoRquest req) {
		prodService.atualizarBySku(sku, req.precoCentavos());
	}
	
	
	@PutMapping("/{sku}/status")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void atualizarStatus (@PathVariable String sku) {
		
		var prod = prodService.getBySku(sku);
		
		if (prod.isAtivo())
			prodService.desativarBySku(sku);
		else
			prodService.ativarBySku(sku);
	}
}
