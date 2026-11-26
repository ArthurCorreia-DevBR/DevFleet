package com.devfleet.trip.service;

import com.devfleet.driver.exception.NonExistentDriver;
import com.devfleet.driver.repository.MotoristaRepository;
import com.devfleet.trip.entity.Viagem;
import com.devfleet.trip.exception.RequiredField;
import com.devfleet.trip.exception.TripNotFound;
import com.devfleet.trip.repository.ViagemRepository;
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

    //Criar uma viagem.
    public void postViagem(Viagem viagem){
        if (viagem.getDestino() == null || viagem.getOrigem() == null ||
                    viagem.getPrevisaoChegada() == null || viagem.getDataHoraPartida() == null ||
                    viagem.getStatus() == null || viagem.getMotorista() == null ||
                    viagem.getVeiculo() == null || viagem.getDestino().isBlank() ||
                    viagem.getOrigem().isBlank()){
            throw new RequiredField("Você deve preencher os campos obrigatórios");
        } // Verificação de motorista.
        else if (!motoristaRepository.existsByCpf(viagem.getMotorista().getCpf())){
            throw new NonExistentDriver("Motorista não encontrado: Verifique o CPF");
        } // Verificação de veículo.
        else if (!veiculoRepository.existsByPlaca(viagem.getVeiculo().getPlaca())){
            throw new VehicleNotFound("Veículo não encontrado: Verifique a placa");
    }
        viagemRepository.saveAndFlush(viagem);
    }

    //Consultar(get) viagem
    public Viagem getViagem(Long id){
        return viagemRepository.findById(id).orElseThrow(() ->
                new TripNotFound("Viagem não encontrada"));
    }

    //Deletar viagem
    public void deleteViagem(Long id){
        Viagem exist = getViagem(id);
        viagemRepository.deleteById(exist.getId());
    }

    //Atualizar viagem
    public void updateViagem(Long id, Viagem viagem){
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
                .destino(viagem.getDestino() ==  null ?
                        viagemAntiga.getDestino() : viagem.getDestino())
                .dataHoraPrevistaPartida(viagemAntiga.getDataHoraPrevistaPartida())
                .dataHoraPartida(viagem.getDataHoraPartida() == null ?
                        viagemAntiga.getDataHoraPartida() : viagem.getDataHoraPartida())
                .previsaoChegada(viagemAntiga.getPrevisaoChegada())
                .dataHoraChegada(viagem.getDataHoraChegada() == null ?
                        viagemAntiga.getDataHoraChegada() : viagem.getDataHoraChegada())
                .quilometragemInicial(viagemAntiga.getQuilometragemInicial())
                .quilometragemFinal(viagem.getQuilometragemFinal() == null ?
                        viagemAntiga.getQuilometragemFinal() : viagem.getQuilometragemFinal())
                .status(viagem.getStatus() == null ?
                        viagemAntiga.getStatus() : viagem.getStatus())
                .motorista(viagemAntiga.getMotorista())
                .veiculo(viagemAntiga.getVeiculo())
                .build();

        viagemRepository.saveAndFlush(newViagem);
    }

}
