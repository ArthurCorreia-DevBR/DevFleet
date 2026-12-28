package com.devfleet.workshop.dto;

public record OficinaResponseDTO(Long id,
                                 String nome,
                                 String cnpj,
                                 String telefone,
                                 String email,
                                 String endereco) {
}
