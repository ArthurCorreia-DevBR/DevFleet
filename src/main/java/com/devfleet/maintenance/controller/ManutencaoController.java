package com.devfleet.maintenance.controller;

import com.devfleet.maintenance.dto.ManutencaoRequestDTO;
import com.devfleet.maintenance.dto.ManutencaoResponseDTO;
import com.devfleet.maintenance.service.ManutencaoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/manutencoes")
@RequiredArgsConstructor
public class ManutencaoController {

    //Injeção de dependência
    private final ManutencaoService manutencaoService;

    //Post
    @PostMapping
    public ResponseEntity<ManutencaoResponseDTO> postManutencao (@Valid @RequestBody
                                                                 ManutencaoRequestDTO manutencaoRequestDTO){
        return ResponseEntity.status(HttpStatus.CREATED).body(manutencaoService.postManutencao(manutencaoRequestDTO));
    }

    //Get
    @GetMapping("/{id}")
    public ResponseEntity<ManutencaoResponseDTO> getManutencao (@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(manutencaoService.getManutencao(id));
    }

    //Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteManutencao (@PathVariable Long id){
        manutencaoService.deleteManutencao(id);
        return ResponseEntity.noContent().build();
    }

    //Put
    @PutMapping("/{id}")
    public ResponseEntity<ManutencaoResponseDTO> putManutencao (@PathVariable Long id,
                                                               @RequestBody ManutencaoRequestDTO manutencaoRequestDTO){
        return ResponseEntity.status(HttpStatus.OK).body(manutencaoService.putManutencao(id, manutencaoRequestDTO));
    }
}
