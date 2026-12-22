package com.devfleet.vehicle.dto.mapper;

import com.devfleet.vehicle.dto.VeiculoRequestDTO;
import com.devfleet.vehicle.dto.VeiculoResponseDTO;
import com.devfleet.vehicle.entity.Veiculo;
import org.springframework.stereotype.Component;

@Component
public class VeiculoMapper {

    //Conversão para entidade
    public Veiculo toEntity (VeiculoRequestDTO veiculoDTO){
        Veiculo veiculo = new Veiculo(null,
                veiculoDTO.placa(),
                veiculoDTO.marca(),
                veiculoDTO.modelo(),
                veiculoDTO.anoFabricacao(),
                veiculoDTO.anoModelo(),
                veiculoDTO.quilometragemAtual(),
                veiculoDTO.statusVeiculo());

        return veiculo;
    }

    //Conversão para DTO.
    public VeiculoResponseDTO toResponse (Veiculo veiculo){
        VeiculoResponseDTO veiculoResponseDTO = new VeiculoResponseDTO(veiculo.getId(),
                veiculo.getPlaca(),
                veiculo.getMarca(),
                veiculo.getModelo(),
                veiculo.getAnoFabricacao(),
                veiculo.getAnoModelo(),
                veiculo.getQuilometragemAtual(),
                veiculo.getStatus());

        return veiculoResponseDTO;
    }

}
