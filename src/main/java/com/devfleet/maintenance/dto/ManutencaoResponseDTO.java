package com.devfleet.maintenance.dto;

import com.devfleet.maintenance.enums.StatusManutencao;
import com.devfleet.maintenance.enums.TipoManutencao;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ManutencaoResponseDTO(Long id,
                                    String descricao,
                                    TipoManutencao tipoManutencao,
                                    StatusManutencao statusManutencao,
                                    LocalDateTime dataAbertura,
                                    LocalDateTime dataConclusao,
                                    Long quilometragem,
                                    BigDecimal custo,
                                    Long veiculoId,
                                    Long oficinaId) {
}
