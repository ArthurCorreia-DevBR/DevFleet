package com.devfleet.driver.service;

import com.devfleet.driver.dto.MotoristaRequestDTO;
import com.devfleet.driver.dto.MotoristaResponseDTO;
import com.devfleet.driver.dto.mapper.DriverMapper;
import com.devfleet.driver.enums.StatusMotorista;
import com.devfleet.driver.repository.MotoristaRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class MotoristaServiceTest {

    @InjectMocks
    private MotoristaService motoristaService;

    @Mock
    private MotoristaRepository motoristaRepository;

    @Mock
    private DriverMapper driverMapper;

    @Test
    @DisplayName("Deve cadastrar um motorista")
    public void deveCadastrarMotorista(){

        MotoristaRequestDTO expected = new MotoristaRequestDTO(
                "Rafael Henrique Martins",
                "52998224725",
                "87456321980",
                "AB",
                LocalDate.of(2030, 8, 20),
                "51987654321",
                StatusMotorista.ATIVO);

        Mockito.when(driverMapper.toEntity(Mockito.any())).thenCallRealMethod();
        Mockito.when(driverMapper.toResponse(Mockito.any())).thenCallRealMethod();

        var resultado =Assertions.assertDoesNotThrow(
                () -> motoristaService.postDriver(expected));

        System.out.println("EXPECTED: " + expected);
        System.out.println("RESULTADO: " + resultado);

    }

}