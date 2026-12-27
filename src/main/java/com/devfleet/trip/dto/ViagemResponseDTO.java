package com.devfleet.trip.dto;

import com.devfleet.trip.enums.StatusViagem;
import java.time.LocalDateTime;

public record ViagemResponseDTO(Long id,
                                String origem,
                                String destino,
                                LocalDateTime dataHoraPrevistaPartida,
                                LocalDateTime dataHoraPartida,
                                LocalDateTime previsaoChegada,
                                LocalDateTime dataHoraChegada,
                                Long quilometragemInicial,
                                Long quilometragemFinal,
                                StatusViagem statusViagem,
                                Long motorista,
                                Long veiculo) {
}
