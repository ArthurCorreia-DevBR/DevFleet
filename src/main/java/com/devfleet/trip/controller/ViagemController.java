package com.devfleet.trip.controller;

import com.devfleet.trip.dto.ViagemRequestDTO;
import com.devfleet.trip.dto.ViagemResponseDTO;
import com.devfleet.trip.service.ViagemService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/viagens")
@RequiredArgsConstructor
public class ViagemController {

    //Injeção de dependência
    private final ViagemService viagemService;

    //Post
    @PostMapping
    public ResponseEntity<ViagemResponseDTO> postViagem (@Valid @RequestBody
                                                         ViagemRequestDTO viagemRequestDTO){
        return ResponseEntity.status(HttpStatus.CREATED).body(viagemService.postViagem(viagemRequestDTO));
    }

    //Get
    @GetMapping("/{id}")
    public ResponseEntity<ViagemResponseDTO> getViagem(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(viagemService.getViagem(id));
    }

    //Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteViagem (@PathVariable Long id){
        viagemService.deleteViagem(id);
        return ResponseEntity.noContent().build();
    }

    //Put
    @PutMapping("/{id}")
    public ResponseEntity<ViagemResponseDTO> putViagem (@PathVariable Long id,
                                                        @RequestBody ViagemRequestDTO viagemRequestDTO){
        return ResponseEntity.status(HttpStatus.OK).body(viagemService.putViagem(id, viagemRequestDTO));
    }

}
