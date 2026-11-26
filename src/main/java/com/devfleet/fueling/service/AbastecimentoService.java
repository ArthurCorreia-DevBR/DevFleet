package com.devfleet.fueling.service;

import com.devfleet.fueling.entity.Abastecimento;
import com.devfleet.fueling.exceptions.RefuelingNotFound;
import com.devfleet.fueling.repository.AbastecimentoRepository;
import com.devfleet.trip.exception.RequiredField;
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

    //adicionar um abastecimento
    public void postAbastecimento(Abastecimento abastecimento){
        if (abastecimento.getDataHoraAbastecimento() == null || abastecimento.getTipoCombustivel() == null ||
            abastecimento.getQuantidadeLitros() == null || abastecimento.getPrecoPorLitro() == null ||
            abastecimento.getQuilometragem() == null || abastecimento.getVeiculo() == null){
            throw new RequiredField("Error: Verifique os campos obrigatórios");
        }
        else if (!veiculoRepository.existsById(abastecimento.getVeiculo().getId())){
            throw new VehicleNotFound("Error: Veículo não encontrado");
        }
        abastecimentoRepository.saveAndFlush(abastecimento);
    }

    //Consultar abastecimento
    public Abastecimento getAbastecimento(Long id){
        return abastecimentoRepository.findById(id).orElseThrow(()
                -> new RefuelingNotFound("Error: Abastecimento não encontrado"));
    }

    //Deletar abastecimento
    public void deleteAbastecimento(Long id){
        Abastecimento exist = getAbastecimento(id);
        abastecimentoRepository.deleteById(exist.getId());
    }

    //Atualizar abastecimento
    public void putAbastecimento(Long id, Abastecimento abastecimento){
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
                .dataHoraAbastecimento(abastecimento.getDataHoraAbastecimento() == null ?
                        abastecimentoAntigo.getDataHoraAbastecimento() : abastecimento.getDataHoraAbastecimento())
                .tipoCombustivel(abastecimento.getTipoCombustivel() == null ?
                        abastecimentoAntigo.getTipoCombustivel() : abastecimento.getTipoCombustivel())
                .quantidadeLitros(abastecimento.getQuantidadeLitros() == null ?
                        abastecimentoAntigo.getQuantidadeLitros() : abastecimento.getQuantidadeLitros())
                .precoPorLitro(abastecimento.getPrecoPorLitro() == null ?
                        abastecimentoAntigo.getPrecoPorLitro() : abastecimento.getPrecoPorLitro())
                .posto(abastecimento.getPosto() == null ?
                        abastecimentoAntigo.getPosto() : abastecimento.getPosto())
                .quilometragem(abastecimentoAntigo.getQuilometragem())
                .veiculo(abastecimentoAntigo.getVeiculo())
                .build();

                abastecimentoRepository.saveAndFlush(newAbastecimento);
    }

}
