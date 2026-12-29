package com.devfleet.workshop.service;

import com.devfleet.workshop.dto.OficinaRequestDTO;
import com.devfleet.workshop.dto.OficinaResponseDTO;
import com.devfleet.workshop.dto.mapper.OficinaMapper;
import com.devfleet.workshop.entity.Oficina;
import com.devfleet.workshop.exceptions.*;
import com.devfleet.workshop.repository.OficinaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OficinaService {

    //Injeção de dependencia.
    private final OficinaRepository oficinaRepository;

    private final OficinaMapper oficinaMapper;

    //Adicionando uma oficina.
    public OficinaResponseDTO postOficina(OficinaRequestDTO oficinaDTO){
        //CNPJ já cadastrado
        if (oficinaRepository.existsByCnpj(oficinaDTO.cnpj())){
            throw new CNPJAlreadyRegistered("Este CNPJ já foi utilizado");
        }
        //Campo "nome" vazio
        else if (oficinaDTO.nome() == null || oficinaDTO.nome().isBlank()) {
            throw new NameRequired("O campo 'nome' deve ser informado");
        }
        //Nome com mais de 120 caracteres
        else if (oficinaDTO.nome().length() > 120){
            throw new NameTooLong("O campo 'nome' não pode ultrapassar 120 caracteres");
        }
        //Ou Email ou telefone obrigatórios
        else if ((oficinaDTO.email() == null || oficinaDTO.email().isBlank()) &&
                (oficinaDTO.telefone() == null || oficinaDTO.telefone().isBlank())){
            throw new PhoneOrEmailRequire("Você deve escolher entre telefone e e-mail");
        }

        Oficina oficinaEntity = oficinaMapper.toEntity(oficinaDTO);

        oficinaRepository.saveAndFlush(oficinaEntity);

        return oficinaMapper.toResponse(oficinaEntity);
    }

    //Consultar Oficina
    public OficinaResponseDTO getOficina(Long id){
        Oficina oficinaEntity = oficinaRepository.findById(id).orElseThrow(() ->
                new WorkShopNotFound("Oficina não encontrada"));

        return oficinaMapper.toResponse(oficinaEntity);
    }

    //Deletar Oficina
    public void deleteOficina(Long id){
        OficinaResponseDTO exist = getOficina(id);
        oficinaRepository.deleteById(exist.id());
    }

    //Atualizar Oficina
    public OficinaResponseDTO putOficina(Long id, OficinaRequestDTO oficina){

        //Consumindo oficina antiga.
        Oficina oldOficina = oficinaRepository.findById(id).orElseThrow(() ->
                new WorkShopNotFound("Oficina não encontrada"));

        //Atualizando Oficina.
        //CNPJ imutável;
        Oficina newOficina = Oficina.builder()
                .id(oldOficina.getId())
                .email(oficina.email() != null ?
                        oficina.email() : oldOficina.getEmail())
                .endereco(oficina.endereco() != null ?
                        oficina.endereco() : oldOficina.getEndereco())
                .nome(oficina.nome() != null ?
                        oficina.nome() : oldOficina.getNome())
                .telefone(oficina.telefone() != null ?
                        oficina.telefone() : oldOficina.getTelefone())
                .cnpj(oldOficina.getCnpj())
                .build();

        oficinaRepository.saveAndFlush(newOficina);
        return oficinaMapper.toResponse(newOficina);
    }

}
