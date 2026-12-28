package com.devfleet.fueling.dto;

import com.devfleet.fueling.enums.TipoCombustivel;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record AbastecimentoRequestDTO(LocalDateTime dataHoraAbastecimento,
                                      TipoCombustivel tipoCombustivel,
                                      BigDecimal quantidadeLitros,
                                      BigDecimal precoPorLitro,
                                      Long quilometragem,
                                      String posto,
                                      Long veiculoId) {
}
