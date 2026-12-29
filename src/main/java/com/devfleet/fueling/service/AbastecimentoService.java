package com.devfleet.fueling.service;

import com.devfleet.fueling.dto.AbastecimentoRequestDTO;
import com.devfleet.fueling.dto.AbastecimentoResponseDTO;
import com.devfleet.fueling.dto.mapper.AbastecimentoMapper;
import com.devfleet.fueling.entity.Abastecimento;
import com.devfleet.fueling.exceptions.RefuelingNotFound;
import com.devfleet.fueling.repository.AbastecimentoRepository;
import com.devfleet.trip.exception.RequiredField;
import com.devfleet.vehicle.entity.Veiculo;
import com.devfleet.vehicle.exceptions.VehicleNotFound;
import com.devfleet.vehicle.repository.VeiculoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AbastecimentoService {

    //Injeção de depencias
    private final VeiculoRepository veiculoRepository;

    private final AbastecimentoRepository abastecimentoRepository;

    private final AbastecimentoMapper abastecimentoMapper;

    //adicionar um abastecimento
    public AbastecimentoResponseDTO postAbastecimento(AbastecimentoRequestDTO abastecimentoRequestDTO){
        if (abastecimentoRequestDTO.dataHoraAbastecimento() == null || abastecimentoRequestDTO.tipoCombustivel() == null ||
            abastecimentoRequestDTO.quantidadeLitros() == null || abastecimentoRequestDTO.precoPorLitro() == null ||
            abastecimentoRequestDTO.quilometragem() == null || abastecimentoRequestDTO.veiculoId() == null){
            throw new RequiredField("Error: Verifique os campos obrigatórios");
        }

        Veiculo veiculo = veiculoRepository.findById(abastecimentoRequestDTO.veiculoId()).orElseThrow(() ->
                new VehicleNotFound("Veículo não encontrado"));

        Abastecimento abastecimentoEntity = abastecimentoMapper.toEntity(abastecimentoRequestDTO, veiculo);

        abastecimentoRepository.saveAndFlush(abastecimentoEntity);

        return abastecimentoMapper.toResponse(abastecimentoEntity);
    }

    //Consultar abastecimento
    public AbastecimentoResponseDTO getAbastecimento(Long id){
        Abastecimento abastecimentoEntity = abastecimentoRepository.findById(id).orElseThrow(()
                -> new RefuelingNotFound("Error: Abastecimento não encontrado"));

        return abastecimentoMapper.toResponse(abastecimentoEntity);
    }

    //Deletar abastecimento
    public void deleteAbastecimento(Long id){
        AbastecimentoResponseDTO exist = getAbastecimento(id);
        abastecimentoRepository.deleteById(exist.id());
    }

    //Atualizar abastecimento
    public AbastecimentoResponseDTO putAbastecimento(Long id, AbastecimentoRequestDTO abastecimento){
        //Consumindo abastecimento antigo.
        Abastecimento abastecimentoAntigo = abastecimentoRepository.findById(id).orElseThrow(()
                -> new RefuelingNotFound("Abastecimento não encontrado"));

        //Atualizando novo abastecimento
        Abastecimento newAbastecimento = Abastecimento.builder()
                /*
                * Valores Imutáveis:
                * Quilomentragem;
                * Veículo.
                */
                .id(abastecimentoAntigo.getId())
                .dataHoraAbastecimento(abastecimento.dataHoraAbastecimento() == null ?
                        abastecimentoAntigo.getDataHoraAbastecimento() : abastecimento.dataHoraAbastecimento())
                .tipoCombustivel(abastecimento.tipoCombustivel() == null ?
                        abastecimentoAntigo.getTipoCombustivel() : abastecimento.tipoCombustivel())
                .quantidadeLitros(abastecimento.quantidadeLitros() == null ?
                        abastecimentoAntigo.getQuantidadeLitros() : abastecimento.quantidadeLitros())
                .precoPorLitro(abastecimento.precoPorLitro() == null ?
                        abastecimentoAntigo.getPrecoPorLitro() : abastecimento.precoPorLitro())
                .posto(abastecimento.posto() == null ?
                        abastecimentoAntigo.getPosto() : abastecimento.posto())
                .quilometragem(abastecimentoAntigo.getQuilometragem())
                .veiculo(abastecimentoAntigo.getVeiculo())
                .build();

                abastecimentoRepository.saveAndFlush(newAbastecimento);

                return abastecimentoMapper.toResponse(newAbastecimento);
    }

}
