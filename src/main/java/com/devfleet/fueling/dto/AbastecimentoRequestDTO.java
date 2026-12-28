package com.devfleet.fueling.dto;

import com.devfleet.fueling.enums.TipoCombustivel;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record AbastecimentoRequestDTO(LocalDateTime dataHoraAbastecimento,
                                      TipoCombustivel tipoCombustivel,
                                      @Digits(integer = 7, fraction = 3) BigDecimal quantidadeLitros,
                                      @Digits(integer = 7, fraction = 3) BigDecimal precoPorLitro,
                                      Long quilometragem,
                                      @Size(max = 100) String posto,
                                      Long veiculoId) {
}
