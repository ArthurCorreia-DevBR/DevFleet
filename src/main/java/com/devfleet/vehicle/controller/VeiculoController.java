package com.devfleet.vehicle.controller;

import com.devfleet.vehicle.dto.VeiculoRequestDTO;
import com.devfleet.vehicle.dto.VeiculoResponseDTO;
import com.devfleet.vehicle.service.VeiculoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/veiculos")
@RequiredArgsConstructor
public class VeiculoController {

    //Injeção de dependência
    private final VeiculoService veiculoService;

    //Post
    @PostMapping
    public ResponseEntity<VeiculoResponseDTO> postVeiculo (@Valid @RequestBody
                                                           VeiculoRequestDTO veiculoRequestDTO){
        return ResponseEntity.status(HttpStatus.CREATED).body(veiculoService.postCar(veiculoRequestDTO));
    }

    //Get
    @GetMapping("/{id}")
    public ResponseEntity<VeiculoResponseDTO> getVeiculo (@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(veiculoService.getVehicle(id));
    }

    //Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVeiculo (@PathVariable Long id){
        veiculoService.deleteVehicle(id);
        return ResponseEntity.noContent().build();
    }

    //Put
    @PutMapping("/{id}")
    public ResponseEntity<VeiculoResponseDTO> putVeiculo (@PathVariable Long id,
                                                          @RequestBody VeiculoRequestDTO veiculoRequestDTO){
        return ResponseEntity.status(HttpStatus.OK).body(veiculoService.putVehicle(id, veiculoRequestDTO));
    }
}
