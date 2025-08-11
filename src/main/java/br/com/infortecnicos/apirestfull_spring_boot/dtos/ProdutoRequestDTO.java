package br.com.infortecnicos.apirestfull_spring_boot.dtos;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProdutoRequestDTO {
    private String nome;
    private BigDecimal valor;
}
