package com.devfleet.trip.service;

import com.devfleet.driver.entity.Motorista;
import com.devfleet.driver.exception.NonExistentDriver;
import com.devfleet.driver.repository.MotoristaRepository;
import com.devfleet.trip.dto.ViagemRequestDTO;
import com.devfleet.trip.dto.ViagemResponseDTO;
import com.devfleet.trip.dto.mapper.ViagemMapper;
import com.devfleet.trip.entity.Viagem;
import com.devfleet.trip.exception.RequiredField;
import com.devfleet.trip.exception.TripNotFound;
import com.devfleet.trip.repository.ViagemRepository;
import com.devfleet.vehicle.entity.Veiculo;
import com.devfleet.vehicle.exceptions.VehicleNotFound;
import com.devfleet.vehicle.repository.VeiculoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class ViagemService {

    //Injeção de dependencia
    private final MotoristaRepository motoristaRepository;

    private final ViagemRepository viagemRepository;

    private final VeiculoRepository veiculoRepository;

    private final ViagemMapper viagemMapper;

    //Criar uma viagem.
    public ViagemResponseDTO postViagem(ViagemRequestDTO viagem) {
        // Validar campos obrigatórios.
        if (viagem.destino() == null || viagem.origem() == null ||
                viagem.dataHoraPrevistaPartida() == null ||
                viagem.previsaoChegada() == null ||
                viagem.statusViagem() == null ||
                viagem.motoristaId() == null ||
                viagem.veiculoId() == null ||
                viagem.destino().isBlank() ||
                viagem.origem().isBlank()) {

            throw new RequiredField("Você deve preencher os campos obrigatórios");
        }

        // Verificar e recuperar motorista.
        Motorista motorista = motoristaRepository.findById(viagem.motoristaId())
                .orElseThrow(() ->
                        new NonExistentDriver("Motorista não encontrado"));

        // Verificar e recuperar veículo.
        Veiculo veiculo = veiculoRepository.findById(viagem.veiculoId())
                .orElseThrow(() ->
                        new VehicleNotFound("Veículo não encontrado"));


        Viagem viagemEntity = viagemMapper.toEntity(viagem, motorista, veiculo);

        viagemRepository.saveAndFlush(viagemEntity);
        return viagemMapper.toResponse(viagemEntity);
    }

    //Consultar(get) viagem
    public ViagemResponseDTO getViagem(Long id){
        Viagem viagem = viagemRepository.findById(id).orElseThrow(() ->
                new TripNotFound("Viagem não encontrada"));

        return viagemMapper.toResponse(viagem);
    }

    //Deletar viagem
    public void deleteViagem(Long id){
        ViagemResponseDTO validacao = getViagem(id);
        viagemRepository.deleteById(validacao.id());
    }

    //Atualizar viagem
    public ViagemResponseDTO putViagem(Long id, ViagemRequestDTO viagem){
        //Consumir viagem antiga
        Viagem viagemAntiga = viagemRepository.findById(id).orElseThrow(() ->
                new TripNotFound("Viagem não encontrada"));

        //Builder com nova viagem
        Viagem newViagem = Viagem.builder()
                /*
                Campos imutáveis:
                * id;
                * origem
                * previsaoChegada
                * quilometragem inicial
                * motorista
                * veiculo
                */
                .id(viagemAntiga.getId())
                .origem(viagemAntiga.getOrigem())
                .destino(viagem.destino() ==  null ?
                        viagemAntiga.getDestino() : viagem.destino())
                .dataHoraPrevistaPartida(viagemAntiga.getDataHoraPrevistaPartida())
                .dataHoraPartida(viagem.dataHoraPartida() == null ?
                        viagemAntiga.getDataHoraPartida() : viagem.dataHoraPartida())
                .previsaoChegada(viagemAntiga.getPrevisaoChegada())
                .dataHoraChegada(viagem.dataHoraChegada() == null ?
                        viagemAntiga.getDataHoraChegada() : viagem.dataHoraChegada())
                .quilometragemInicial(viagemAntiga.getQuilometragemInicial())
                .quilometragemFinal(viagem.quilometragemFinal() == null ?
                        viagemAntiga.getQuilometragemFinal() : viagem.quilometragemFinal())
                .status(viagem.statusViagem() == null ?
                        viagemAntiga.getStatus() : viagem.statusViagem())
                .motorista(viagemAntiga.getMotorista())
                .veiculo(viagemAntiga.getVeiculo())
                .build();

        viagemRepository.saveAndFlush(newViagem);
        return viagemMapper.toResponse(newViagem);
    }

}
