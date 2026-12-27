package com.devfleet.trip.dto;

import com.devfleet.trip.enums.StatusViagem;
import java.time.LocalDateTime;

public record ViagemRequestDTO(String origem,
                               String destino,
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
