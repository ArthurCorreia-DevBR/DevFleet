package com.devfleet.maintenance.dto;

import com.devfleet.maintenance.enums.StatusManutencao;
import com.devfleet.maintenance.enums.TipoManutencao;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ManutencaoRequestDTO(@Size (max = 255) String descricao,
                                   TipoManutencao tipoManutencao,
                                   StatusManutencao statusManutencao,
                                   LocalDateTime dataAbertura,
                                   LocalDateTime dataConclusao,
                                   Long quilometragem,
                                   @Digits(integer = 10, fraction = 2) BigDecimal custo,
                                   Long veiculoId,
                                   Long oficinaId) {
}
