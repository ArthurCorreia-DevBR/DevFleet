package com.devfleet.fueling.dto.mapper;

import com.devfleet.fueling.dto.AbastecimentoRequestDTO;
import com.devfleet.fueling.dto.AbastecimentoResponseDTO;
import com.devfleet.fueling.entity.Abastecimento;
import com.devfleet.vehicle.entity.Veiculo;
import org.springframework.stereotype.Component;

@Component
public class AbastecimentoMapper {

    public Abastecimento toEntity(AbastecimentoRequestDTO abastecimentoRequestDTO, Veiculo veiculo){

        Abastecimento abastecimentoEntity = new Abastecimento(null ,
                abastecimentoRequestDTO.dataHoraAbastecimento(),
                abastecimentoRequestDTO.tipoCombustivel(),
                abastecimentoRequestDTO.quantidadeLitros(),
                abastecimentoRequestDTO.precoPorLitro(),
                abastecimentoRequestDTO.quilometragem(),
                abastecimentoRequestDTO.posto(),
                veiculo);

        return abastecimentoEntity;
    }

    public AbastecimentoResponseDTO toResponse(Abastecimento abastecimentoEntity){

        AbastecimentoResponseDTO abastecimentoResponseDTO = new AbastecimentoResponseDTO(abastecimentoEntity.getId(),
                abastecimentoEntity.getDataHoraAbastecimento(),
                abastecimentoEntity.getTipoCombustivel(),
                abastecimentoEntity.getQuantidadeLitros(),
                abastecimentoEntity.getPrecoPorLitro(),
                abastecimentoEntity.getQuilometragem(),
                abastecimentoEntity.getPosto(),
                abastecimentoEntity.getVeiculo().getId());

        return abastecimentoResponseDTO;
    }
}
