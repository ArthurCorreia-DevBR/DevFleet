package com.devfleet.driver.dto;

import com.devfleet.driver.enums.StatusMotorista;

import java.time.LocalDate;

public record MotoristaRequestDTO(String nome,
                                  String cpf,
                                  String numeroCnh,
                                  String categoriaCnh,
                                  LocalDate validadeCnh,
                                  String telefone,
                                  StatusMotorista statusMotorista) {
}
