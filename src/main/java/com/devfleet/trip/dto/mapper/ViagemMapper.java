package com.devfleet.trip.dto.mapper;

import com.devfleet.driver.entity.Motorista;
import com.devfleet.trip.dto.ViagemRequestDTO;
import com.devfleet.trip.dto.ViagemResponseDTO;
import com.devfleet.trip.entity.Viagem;
import com.devfleet.vehicle.entity.Veiculo;
import org.springframework.stereotype.Component;

@Component
public class ViagemMapper {

    public Viagem toEntity(ViagemRequestDTO viagemRequestDTO, Motorista motorista,
                           Veiculo veiculo){

        Viagem viagemEntity = new Viagem(null,
                viagemRequestDTO.origem(),
                viagemRequestDTO.destino(),
                viagemRequestDTO.dataHoraPrevistaPartida(),
                viagemRequestDTO.dataHoraPartida(),
                viagemRequestDTO.previsaoChegada(),
                viagemRequestDTO.dataHoraChegada(),
                viagemRequestDTO.quilometragemInicial(),
                viagemRequestDTO.quilometragemFinal(),
                viagemRequestDTO.statusViagem(),
                motorista,
                veiculo);

        return viagemEntity;
    }

    public ViagemResponseDTO toResponse (Viagem viagem){

        ViagemResponseDTO viagemResponseDTO = new ViagemResponseDTO(viagem.getId(),
                viagem.getOrigem(),
                viagem.getDestino(),
                viagem.getDataHoraPrevistaPartida(),
                viagem.getDataHoraPartida(),
                viagem.getPrevisaoChegada(),
                viagem.getDataHoraChegada(),
                viagem.getQuilometragemInicial(),
                viagem.getQuilometragemFinal(),
                viagem.getStatus(),
                viagem.getMotorista().getId(),
                viagem.getVeiculo().getId());

        return viagemResponseDTO;
    }
}
