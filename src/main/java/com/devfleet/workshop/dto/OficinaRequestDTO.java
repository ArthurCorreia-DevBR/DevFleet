package com.devfleet.workshop.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;

public record OficinaRequestDTO(@Size(max = 120) String nome,
                                @Size(max = 14) String cnpj,
                                @Size(max = 20) String telefone,
                                @Email(message = "Formato de e-mail inválido") @Size(max = 150) String email,
                                @Size(max = 200) String endereco) {
}
