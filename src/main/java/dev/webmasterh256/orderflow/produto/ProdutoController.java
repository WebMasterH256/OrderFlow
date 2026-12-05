package dev.webmasterh256.orderflow.produto;

import dev.webmasterh256.orderflow.produto.dto.*;
import dev.webmasterh256.orderflow.produto.dto.AtualizarProdutoRequest;
import dev.webmasterh256.orderflow.produto.dto.CriarProdutoRequest;
import dev.webmasterh256.orderflow.produto.dto.ProdutoResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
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
	public ProdutoResponse getBySku(@PathVariable String sku) {
		return prodService.getBySku(sku);
	}
	
	@GetMapping()
	public Page<ProdutoResponse> listarProdutos(Pageable page) {
		return prodService.listar(page);
	}
	
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public ProdutoResponse criarProduto (@Valid @RequestBody CriarProdutoRequest req)
	{
		return prodService.criarProduto(req);
	}
	
	
	@PutMapping("/{sku}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void atualizarBySku (@PathVariable String sku, @Valid @RequestBody AtualizarProdutoRequest req) {
		prodService.atualizarBySku(sku, req.nome(), req.precoCentavos());
	}
	
	@PutMapping("/{sku}/ativo")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void definirAtivo(@PathVariable String sku, @Valid @RequestBody AlterarAtivoRequest req) {
		prodService.definirAtivo(sku, req.ativo());
	}
	
}
