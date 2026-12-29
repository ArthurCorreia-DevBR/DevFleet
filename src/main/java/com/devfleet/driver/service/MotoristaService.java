package com.devfleet.driver.service;

import com.devfleet.driver.dto.MotoristaRequestDTO;
import com.devfleet.driver.dto.MotoristaResponseDTO;
import com.devfleet.driver.dto.mapper.DriverMapper;
import com.devfleet.driver.entity.Motorista;
import com.devfleet.driver.exception.*;
import com.devfleet.driver.repository.MotoristaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MotoristaService {

    //Injeção de dependência
    private final MotoristaRepository repository;
    private final DriverMapper driverMapper;

    //Adicionar um motorista.
    public MotoristaResponseDTO postDriver(MotoristaRequestDTO driver){
        if (repository.existsByCpf(driver.cpf())){
            throw new CPFAlreadyExists("Este CPF já foi cadastrado");
        } else if (repository.existsByNumeroCnh(driver.numeroCnh())){
            throw new DriverLicenseNumberAlreadyExists("Número de CNH já registrado");
        } else {
            Motorista motorista = driverMapper.toEntity(driver);
            repository.saveAndFlush(motorista);
            return driverMapper.toResponse(motorista);
        }
    }

    //Deletar um motorista.
    public void deleteDriver(Long id){
        MotoristaResponseDTO exist = getMotorista(id);
        repository.deleteById(exist.id());
    }

    //Consultar Motorista
    public MotoristaResponseDTO getMotorista(Long id){
        Motorista motorista = repository.findById(id).orElseThrow(
                () -> new NonExistentDriver("Motorista não encontrado")
        );

        return driverMapper.toResponse(motorista);

    }


    //Atualizar Motorista
    public MotoristaResponseDTO putMotorista(Long id, MotoristaRequestDTO newDriver) {
        Motorista antigo = repository.findById(id).orElseThrow(()
                -> new NonExistentDriver("Motorista não encontrado"));

        if (newDriver.numeroCnh() != null &&
                !newDriver.numeroCnh().equals(antigo.getNumeroCnh())) {
            throw new DifferentRegistrationNumberException(
                    "O número da CNH está divergindo do documento original"
            );
        } else if(newDriver.cpf() != null){
            if (!newDriver.cpf().equals(antigo.getCpf())){
            throw new CPFCannotBeChanged("O CPF não pode ser alterado");
            }
        }
            Motorista newUpdate = Motorista.builder()
                    .id(antigo.getId())
                    .nome(newDriver.nome() != null ?
                            newDriver.nome() : antigo.getNome())
                    .cpf(antigo.getCpf())
                    .categoriaCnh(newDriver.categoriaCnh() != null ?
                            newDriver.categoriaCnh() : antigo.getCategoriaCnh())
                    .validadeCnh(newDriver.validadeCnh() != null ?
                            newDriver.validadeCnh() : antigo.getValidadeCnh())
                    .status(newDriver.statusMotorista() != null ?
                            newDriver.statusMotorista() : antigo.getStatus())
                    .telefone(newDriver.telefone() != null ?
                            newDriver.telefone() : antigo.getTelefone())
                    .numeroCnh(antigo.getNumeroCnh())
                    .build();

            repository.saveAndFlush(newUpdate);
            return driverMapper.toResponse(newUpdate);
    }
}
