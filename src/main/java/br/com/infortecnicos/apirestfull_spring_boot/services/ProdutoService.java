package br.com.infortecnicos.apirestfull_spring_boot.services;

import br.com.infortecnicos.apirestfull_spring_boot.dtos.ProdutoRequestDTO;
import br.com.infortecnicos.apirestfull_spring_boot.dtos.ProdutoResponseDTO;
import br.com.infortecnicos.apirestfull_spring_boot.exceptions.ProdutoNotFoundException;
import br.com.infortecnicos.apirestfull_spring_boot.models.Produto;
import br.com.infortecnicos.apirestfull_spring_boot.repositories.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProdutoService {

    @Autowired
    private final ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    public ProdutoResponseDTO salvar(ProdutoRequestDTO dto) {
        Produto produto = new Produto();

        produto.setNome(dto.getNome());
        produto.setValor(dto.getValor());

        Produto salvo = produtoRepository.save(produto);
        return toDTO(salvo);
    }

    public List<ProdutoResponseDTO> listarTodos() {
        return produtoRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public ProdutoResponseDTO buscarPorId(Long id) {
        Produto produto = produtoRepository.findById(id)
                .orElseThrow(() -> new ProdutoNotFoundException(id));
        return toDTO(produto);
    }

    public List<ProdutoResponseDTO> buscaPorInicial(String prefixo) {
        return produtoRepository.findByNomeLike("%" + prefixo + "%")
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public ProdutoResponseDTO atualizar(Long id, ProdutoRequestDTO dto) {
        Produto produto = produtoRepository.findById(id)
                .orElseThrow(() -> new ProdutoNotFoundException(id));

        produto.setNome(dto.getNome());
        produto.setValor(dto.getValor());

        Produto salvo = produtoRepository.save(produto);
        return toDTO(salvo);
    }

    public void remover(Long id) {
        Produto produto = produtoRepository.findById(id)
                .orElseThrow(() -> new ProdutoNotFoundException(id));
        produtoRepository.delete(produto);
    }

    private ProdutoResponseDTO toDTO(Produto produto) {
        return new ProdutoResponseDTO(produto.getId(), produto.getNome(), produto.getValor());
    }
}
