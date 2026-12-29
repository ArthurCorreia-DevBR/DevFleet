package com.devfleet.driver.controller;

import com.devfleet.driver.dto.MotoristaRequestDTO;
import com.devfleet.driver.dto.MotoristaResponseDTO;
import com.devfleet.driver.service.MotoristaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/motoristas")
@RequiredArgsConstructor
public class MotoristaController {

    //Injeção de dependências
    private final MotoristaService motoristaService;

    //Post
    @PostMapping
    public ResponseEntity<MotoristaResponseDTO> postMotorista (@Valid @RequestBody
                                                                   MotoristaRequestDTO motoristaRequestDTO){
        MotoristaResponseDTO responseDTO = motoristaService.postDriver(motoristaRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }

    //Get
    @GetMapping("/{id}")
    public ResponseEntity<MotoristaResponseDTO> getMotorista (@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(motoristaService.getMotorista(id));
    }

    //Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMotorista (@PathVariable Long id){
        motoristaService.deleteDriver(id);
        return ResponseEntity.noContent().build();
    }

    //Put
    @PutMapping("/{id}")
    public ResponseEntity<MotoristaResponseDTO> putMotorista (@PathVariable Long id,
                                                              @RequestBody MotoristaRequestDTO motoristaRequestDTO){
        return ResponseEntity.status(HttpStatus.OK).body(motoristaService.putMotorista(id, motoristaRequestDTO));
    }
}
