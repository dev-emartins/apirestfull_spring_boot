package br.com.infortecnicos.apirestfull_spring_boot.exceptions;

public class ProdutoNotFoundException extends RuntimeException {
    public ProdutoNotFoundException(Long id) {
        super("O produto com id: " + id + " não encontrado." ); }
}
