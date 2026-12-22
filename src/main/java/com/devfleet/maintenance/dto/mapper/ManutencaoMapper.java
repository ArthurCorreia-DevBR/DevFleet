package com.devfleet.maintenance.dto.mapper;

import com.devfleet.maintenance.dto.ManutencaoRequestDTO;
import com.devfleet.maintenance.dto.ManutencaoResponseDTO;
import com.devfleet.maintenance.entity.Manutencao;
import com.devfleet.vehicle.entity.Veiculo;
import com.devfleet.workshop.entity.Oficina;
import org.springframework.stereotype.Component;

@Component
public class ManutencaoMapper {

    //Conversor para entidade
    public Manutencao toEntity (ManutencaoRequestDTO manutencaoRequestDTO, Veiculo veiculo,
                                Oficina oficina){
        Manutencao manutencao = new Manutencao(null,
                manutencaoRequestDTO.descricao(),
                manutencaoRequestDTO.tipoManutencao(),
                manutencaoRequestDTO.statusManutencao(),
                manutencaoRequestDTO.dataAbertura(),
                manutencaoRequestDTO.dataConclusao(),
                manutencaoRequestDTO.quilometragem(),
                manutencaoRequestDTO.custo(),
                veiculo,
                oficina);

        return manutencao;
    }

    //Conversor para DTO
    public ManutencaoResponseDTO toResponse(Manutencao manutencao){
        ManutencaoResponseDTO manutencaoResponseDTO = new ManutencaoResponseDTO(manutencao.getId(),
                manutencao.getDescricao(),
                manutencao.getTipoManutencao(),
                manutencao.getStatusManutencao(),
                manutencao.getDataAbertura(),
                manutencao.getDataConclusao(),
                manutencao.getQuilometragem(),
                manutencao.getCusto(),
                manutencao.getVeiculo().getId(),
                manutencao.getOficina().getId());

        return manutencaoResponseDTO;
    }

}
