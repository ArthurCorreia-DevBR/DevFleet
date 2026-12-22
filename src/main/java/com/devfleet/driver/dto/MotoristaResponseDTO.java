package com.devfleet.driver.dto;

import com.devfleet.driver.enums.StatusMotorista;

import java.time.LocalDate;

public record MotoristaResponseDTO(Long id,
                                   String nome,
                                   String cpf,
                                   String numeroCnh,
                                   String categoriaCnh,
                                   LocalDate validadeCnh,
                                   String telefone,
                                   StatusMotorista statusMotorista) {
}
