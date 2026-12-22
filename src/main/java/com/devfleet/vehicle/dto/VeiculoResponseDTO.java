package com.devfleet.vehicle.dto;

import com.devfleet.vehicle.enums.StatusVeiculo;

public record VeiculoResponseDTO(Long id,
                                 String placa,
                                 String marca,
                                 String modelo,
                                 Integer anoFabricacao,
                                 Integer anoModelo,
                                 Long quilometragemAtual,
                                 StatusVeiculo statusVeiculo) {
}
