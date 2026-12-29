package com.devfleet.workshop.controller;

import com.devfleet.workshop.dto.OficinaRequestDTO;
import com.devfleet.workshop.dto.OficinaResponseDTO;
import com.devfleet.workshop.service.OficinaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/oficinas")
@RequiredArgsConstructor
public class OficinaController {

    //Injeção de dependência
    private final OficinaService oficinaService;

    //Post
    @PostMapping
    public ResponseEntity<OficinaResponseDTO> postOficina (@RequestBody @Valid OficinaRequestDTO oficinaRequestDTO){
        return ResponseEntity.status(HttpStatus.CREATED).body(oficinaService.postOficina(oficinaRequestDTO));
    }

    //Get
    @GetMapping("/{id}")
    public ResponseEntity<OficinaResponseDTO> getOficina (@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(oficinaService.getOficina(id));
    }

    //Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOficina (@PathVariable Long id){
        oficinaService.deleteOficina(id);
        return ResponseEntity.noContent().build();
    }

    //Put
    @PutMapping("/{id}")
    public ResponseEntity<OficinaResponseDTO> putOficina (@PathVariable Long id,
                                                          @RequestBody OficinaRequestDTO oficinaRequestDTO){
        return ResponseEntity.status(HttpStatus.OK).body(oficinaService.putOficina(id, oficinaRequestDTO));
    }

}
