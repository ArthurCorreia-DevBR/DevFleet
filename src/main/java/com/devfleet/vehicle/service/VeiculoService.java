package com.devfleet.vehicle.service;

import com.devfleet.vehicle.dto.VeiculoRequestDTO;
import com.devfleet.vehicle.dto.VeiculoResponseDTO;
import com.devfleet.vehicle.entity.Veiculo;
import com.devfleet.vehicle.exceptions.VehicleAlreadyExistsException;
import com.devfleet.vehicle.exceptions.VehicleNotFound;
import com.devfleet.vehicle.dto.mapper.VeiculoMapper;
import com.devfleet.vehicle.repository.VeiculoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class VeiculoService {

    public final VeiculoRepository veiculoRepository;
    private final VeiculoMapper veiculoMapper;

    //Adicionar um carro
    public VeiculoResponseDTO postCar(VeiculoRequestDTO veiculoDTO){
        if (veiculoRepository.existsByPlaca(veiculoDTO.placa())){
            throw new VehicleAlreadyExistsException("Está placa já foi cadastrada");
        }
        Veiculo veiculo = veiculoMapper.toEntity(veiculoDTO);
        veiculoRepository.saveAndFlush(veiculo);
        return veiculoMapper.toResponse(veiculo);
    }


    //Consultar veiculo
    public VeiculoResponseDTO getVehicle(Long id){
        Veiculo veiculo = veiculoRepository.findById(id).orElseThrow(() ->
                new VehicleNotFound("Veículo não encontrado"));

        return veiculoMapper.toResponse(veiculo);
    }

    //Deletar veiculo.
    public void deleteVehicle(Long id){
        VeiculoResponseDTO veiculo = getVehicle(id);
        veiculoRepository.deleteById(veiculo.id());
    }

    // Atualizar Veículo
    public VeiculoResponseDTO putVehicle(Long id, VeiculoRequestDTO veiculo) {

        // Consumindo informações do veículo antigo.
        Veiculo oldVehicle = veiculoRepository.findById(id).orElseThrow(() ->
                new VehicleNotFound("Veículo não encontrado"));

        // Define qual placa será utilizada na atualização.
        String placaAtualizada = veiculo.placa() != null ?
                veiculo.placa() : oldVehicle.getPlaca();

        // Valida se existe a mesma placa em outro veículo.
        if (veiculoRepository.existsByPlacaAndIdNot(
                placaAtualizada, oldVehicle.getId())) {

            throw new VehicleAlreadyExistsException(
                    "Esta placa já está cadastrada em outro veículo");
        }

        // Informações imutáveis:
        // marca
        // modelo
        // anoFabricacao
        // anoModelo

        // Montando o novo veículo com as novas informações.
        Veiculo newVehicle = Veiculo.builder()
                .id(oldVehicle.getId())
                .placa(placaAtualizada)
                .quilometragemAtual(veiculo.quilometragemAtual() != null ?
                        veiculo.quilometragemAtual() : oldVehicle.getQuilometragemAtual())
                .status(veiculo.statusVeiculo() != null ?
                        veiculo.statusVeiculo() : oldVehicle.getStatus())
                .marca(oldVehicle.getMarca())
                .modelo(oldVehicle.getModelo())
                .anoFabricacao(oldVehicle.getAnoFabricacao())
                .anoModelo(oldVehicle.getAnoModelo())
                .build();

        veiculoRepository.saveAndFlush(newVehicle);
        return veiculoMapper.toResponse(newVehicle);
    }


}
