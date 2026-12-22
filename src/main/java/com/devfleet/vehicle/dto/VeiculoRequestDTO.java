package com.devfleet.vehicle.dto;

import com.devfleet.vehicle.enums.StatusVeiculo;

public record VeiculoRequestDTO(String placa,
                                String marca,
                                String modelo,
                                Integer anoFabricacao,
                                Integer anoModelo,
                                Long quilometragemAtual,
                                StatusVeiculo statusVeiculo) {
}
