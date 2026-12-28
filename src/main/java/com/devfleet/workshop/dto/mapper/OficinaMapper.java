package com.devfleet.workshop.dto.mapper;

import com.devfleet.workshop.dto.OficinaRequestDTO;
import com.devfleet.workshop.dto.OficinaResponseDTO;
import com.devfleet.workshop.entity.Oficina;
import org.springframework.stereotype.Component;

@Component
public class OficinaMapper {

    public Oficina toEntity(OficinaRequestDTO oficinaRequestDTO){

        Oficina oficinaEntity = new Oficina(null, oficinaRequestDTO.nome(),
                oficinaRequestDTO.cnpj(),
                oficinaRequestDTO.telefone(),
                oficinaRequestDTO.email(),
                oficinaRequestDTO.endereco());

        return oficinaEntity;

    }

    public OficinaResponseDTO toResponse (Oficina oficina){

        OficinaResponseDTO oficinaResponseDTO = new OficinaResponseDTO(oficina.getId(),
                oficina.getNome(),
                oficina.getCnpj(),
                oficina.getTelefone(),
                oficina.getEmail(),
                oficina.getEndereco());

        return oficinaResponseDTO;

    }

}
