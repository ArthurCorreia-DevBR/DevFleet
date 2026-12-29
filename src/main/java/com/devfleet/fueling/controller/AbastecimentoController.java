package com.devfleet.fueling.controller;

import com.devfleet.fueling.dto.AbastecimentoRequestDTO;
import com.devfleet.fueling.dto.AbastecimentoResponseDTO;
import com.devfleet.fueling.service.AbastecimentoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/abastecimentos")
@RequiredArgsConstructor
public class AbastecimentoController {

    //Injeção de dependência
    private final AbastecimentoService abastecimentoService;

    //Post
    @PostMapping
    public ResponseEntity<AbastecimentoResponseDTO> postAbastecimento (@Valid @RequestBody
                                                                       AbastecimentoRequestDTO abastecimentoRequestDTO){
        return ResponseEntity.status(HttpStatus.CREATED).body(
                abastecimentoService.postAbastecimento(abastecimentoRequestDTO));
    }

    //Get
    @GetMapping("/{id}")
    public ResponseEntity<AbastecimentoResponseDTO> getAbastecimento (@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(abastecimentoService.getAbastecimento(id));
    }

    //Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAbastecimento (@PathVariable Long id){
        abastecimentoService.deleteAbastecimento(id);
        return ResponseEntity.noContent().build();
    }

    //Put
    @PutMapping("/{id}")
    public ResponseEntity<AbastecimentoResponseDTO> putAbastecimento (@PathVariable Long id,
                                                                      @RequestBody AbastecimentoRequestDTO
                                                                              abastecimentoRequestDTO){
        return ResponseEntity.status(HttpStatus.OK).body(abastecimentoService.putAbastecimento(id,
                abastecimentoRequestDTO));
    }

}
