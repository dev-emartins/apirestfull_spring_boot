package br.com.infortecnicos.apirestfull_spring_boot.controllers;

import br.com.infortecnicos.apirestfull_spring_boot.dtos.ProdutoRequestDTO;
import br.com.infortecnicos.apirestfull_spring_boot.dtos.ProdutoResponseDTO;
import br.com.infortecnicos.apirestfull_spring_boot.services.ProdutoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    @Autowired
    private final ProdutoService produtoService;

    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    @Operation(summary = "Lista todos os produtos", description = "Retorna uma lista com todos os produtos cadastrados no banco de dados.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Listagem concluída com com sucesso.")
    })
    @GetMapping
    public List<ProdutoResponseDTO> listar() {
        return produtoService.listarTodos();
    }

    @Operation(summary = "Busca um produto pelo ID.", description = "Retorna um produto pelo ID fornecido.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Produto encontrato com sucesso."),
            @ApiResponse(responseCode = "404", description = "Produto não encontrado.")
    })
    @GetMapping("/{id}")
    public ProdutoResponseDTO buscarPorId(@PathVariable Long id) {
        return produtoService.buscarPorId(id);
    }

    @Operation(summary = "Faz a busca por produtos com o termo fornecido.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Mesmo com um Array vázio.")
    })
    @GetMapping("/prefix/{prefix}")
    public List<ProdutoResponseDTO> buscarPorPrefixo(@PathVariable String prefix) {
        return produtoService.buscaPorInicial(prefix);
    }

    @Operation(summary = "Cria um novo produto", description = "Adiciona um novo produto no banco de dados.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Produto criado com sucesso.")
    })
    @PostMapping
    public ProdutoResponseDTO salvar(@RequestBody ProdutoRequestDTO dto) {
        return produtoService.salvar(dto);
    }

    @Operation(summary = "Atualiza um produto pelo ID", description = "Atualiza um produto e salva no banco de dados pelo ID fornecido.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Produto atualizado com sucesso."),
            @ApiResponse(responseCode = "404", description = "Produto não encontrado.")
    })
    @PutMapping("/{id}")
    public ProdutoResponseDTO atualizar(@PathVariable Long id, @RequestBody ProdutoRequestDTO dto) {
        return produtoService.atualizar(id, dto);
    }

    @Operation(summary = "Remove um produto pelo ID", description = "Remove um produto pelo ID do banco de dados.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Produto removido com sucesso."),
            @ApiResponse(responseCode = "404", description = "Produto não encontrado.")
    })
    @DeleteMapping("/{id}")
    public void remover(@PathVariable Long id) {
        produtoService.remover(id);
    }
}
