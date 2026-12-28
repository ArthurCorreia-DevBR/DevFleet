package com.devfleet.driver.dto;

import com.devfleet.driver.enums.StatusMotorista;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record MotoristaRequestDTO(@NotBlank @Size(max = 100)
                                  String nome,
                                  @NotBlank
                                  @Pattern(regexp = "\\d{11}", message = "O documento deve conter 11 dígitos")
                                  String cpf,
                                  @NotBlank
                                  @Pattern(regexp = "\\d{11}", message = "O documento deve conter 11 dígitos")
                                  String numeroCnh,
                                  @NotBlank
                                  @Size(max = 3)
                                  String categoriaCnh,
                                  @NotNull
                                  LocalDate validadeCnh,
                                  @Size(max = 20)
                                  String telefone,
                                  @NotNull
                                  StatusMotorista statusMotorista) {
}
