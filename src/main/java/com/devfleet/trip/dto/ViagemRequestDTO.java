package com.devfleet.trip.dto;

import com.devfleet.trip.enums.StatusViagem;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public record ViagemRequestDTO(@Size(max = 150) String origem,
                               @Size(max = 150) String destino,
                               LocalDateTime dataHoraPrevistaPartida,
                               LocalDateTime dataHoraPartida,
                               LocalDateTime previsaoChegada,
                               LocalDateTime dataHoraChegada,
                               Long quilometragemInicial,
                               Long quilometragemFinal,
                               StatusViagem statusViagem,
                               Long motoristaId,
                               Long veiculoId) {
}
