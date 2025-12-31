package com.example.gifts.controller;

import com.example.gifts.dto.Elf.CreateElfRequestDTO;
import com.example.gifts.dto.Elf.ElfResponseDTO;
import com.example.gifts.map.ElfMapper;
import com.example.gifts.service.ElfService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/elves")
public class ElfController {
    private final ElfService elfService;

    public ElfController(ElfService elfService, ElfMapper mapper) {
        this.elfService = elfService;
    }

    @PostMapping
    public ResponseEntity<ElfResponseDTO> createElf(@Valid @RequestBody CreateElfRequestDTO createElfRequestDTO){
        ElfResponseDTO responseDTO= elfService.create(createElfRequestDTO);

        return ResponseEntity
                .created(URI.create("/api/elves/" + responseDTO.getId()))
                .body(responseDTO);
    }

    @GetMapping
    public ResponseEntity<List<ElfResponseDTO>> getAllElves(){
        List<ElfResponseDTO> responseDTOS = elfService.getAll();

        return ResponseEntity.ok(responseDTOS);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ElfResponseDTO> getElfById(@PathVariable Long id){
        ElfResponseDTO responseDTO = elfService.getById(id);

        return ResponseEntity.ok(responseDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteElfById(@PathVariable Long id){
        elfService.delete(id);

        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{elfId}/assign/{giftId}")
    public ResponseEntity<ElfResponseDTO> assignGift(@PathVariable Long elfId, @PathVariable Long giftId){
        ElfResponseDTO responseDTO = elfService.assign(elfId, giftId);

        return ResponseEntity.ok(responseDTO);
    }
}
