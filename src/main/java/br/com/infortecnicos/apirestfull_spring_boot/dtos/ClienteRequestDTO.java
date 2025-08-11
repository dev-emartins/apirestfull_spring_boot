package br.com.infortecnicos.apirestfull_spring_boot.dtos;

import lombok.Data;

@Data
public class ClienteRequestDTO {
    private String nome;
    private String email;
}
