package com.devfleet.workshop.dto;

public record OficinaRequestDTO(String nome,
                                String cnpj,
                                String telefone,
                                String email,
                                String endereco) {
}
