package com.devfleet.vehicle.dto;

import com.devfleet.vehicle.enums.StatusVeiculo;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record VeiculoRequestDTO(@NotBlank @Size(max = 8)
                                String placa,
                                @NotBlank @Size(max = 50)
                                String marca,
                                @NotBlank @Size(max = 60)
                                String modelo,
                                @NotNull
                                Integer anoFabricacao,
                                @NotNull
                                Integer anoModelo,
                                @NotNull
                                Long quilometragemAtual,
                                @NotNull
                                StatusVeiculo statusVeiculo) {
}
