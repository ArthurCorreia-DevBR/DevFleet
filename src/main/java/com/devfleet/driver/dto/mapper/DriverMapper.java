package com.devfleet.driver.dto.mapper;

import com.devfleet.driver.dto.MotoristaRequestDTO;
import com.devfleet.driver.dto.MotoristaResponseDTO;
import com.devfleet.driver.entity.Motorista;
import org.springframework.stereotype.Component;

@Component
public class DriverMapper {

    public Motorista toEntity (MotoristaRequestDTO driveruser){
        Motorista motorista = new Motorista(null,
                driveruser.nome(),
                driveruser.cpf(),
                driveruser.numeroCnh(),
                driveruser.categoriaCnh(),
                driveruser.validadeCnh(),
                driveruser.telefone(),
                driveruser.statusMotorista());

        return motorista;
    }

    public MotoristaResponseDTO toResponse(Motorista motorista){
        MotoristaResponseDTO dto = new MotoristaResponseDTO(motorista.getId(),
                motorista.getNome(),
                motorista.getCpf(),
                motorista.getNumeroCnh(),
                motorista.getCategoriaCnh(),
                motorista.getValidadeCnh(),
                motorista.getTelefone(),
                motorista.getStatus());

        return dto;
    }

}
