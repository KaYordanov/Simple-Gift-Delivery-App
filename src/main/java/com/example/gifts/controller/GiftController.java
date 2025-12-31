package com.example.gifts.controller;

import com.example.gifts.dto.Gift.UpdateGiftRequestDTO;
import com.example.gifts.entity.Gift;
import com.example.gifts.map.GiftMapper;
import jakarta.validation.Valid;
import com.example.gifts.dto.Gift.CreateGiftRequestDTO;
import com.example.gifts.dto.Gift.GiftResponseDTO;
import com.example.gifts.service.GiftService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.gifts.enums.Category;
import com.example.gifts.enums.GiftStatus;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/gifts")
public class GiftController {

    private final GiftService giftService;

    public GiftController(GiftService giftService) {
        this.giftService = giftService;
    }

    @PostMapping
    public ResponseEntity<GiftResponseDTO> createGift (@Valid @RequestBody CreateGiftRequestDTO giftDto){
        GiftResponseDTO responseDTO = giftService.create(giftDto);

        return ResponseEntity
                .created(URI.create("/api/gifts/" + responseDTO.getId()))
                .body(responseDTO);
    }

    @GetMapping
    public ResponseEntity<Page<GiftResponseDTO>> getGifts (
            @RequestParam (required = false) GiftStatus giftStatus,
            @RequestParam(required = false) Category category,
            @RequestParam(required = false) Boolean isWrapped,
            Pageable pageable
    ){
        Page<GiftResponseDTO> response = giftService.getGifts(giftStatus, category, isWrapped, pageable);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<GiftResponseDTO> getGift(@PathVariable Long id){
        GiftResponseDTO responseDTO = giftService.getById(id);

        return ResponseEntity.ok(responseDTO);
    }

    @PutMapping("/{id}")
    public ResponseEntity<GiftResponseDTO> updateGift(@PathVariable Long id,
                                                      @Valid @RequestBody UpdateGiftRequestDTO updateGiftRequestDTO){

        GiftResponseDTO responseDTO = giftService.update(id, updateGiftRequestDTO);

        return ResponseEntity.ok(responseDTO);
    }

    @PatchMapping("/{id}/wrap")
    public ResponseEntity<GiftResponseDTO> updateGift(@PathVariable Long id){

        GiftResponseDTO responseDTO = giftService.wrapGift(id);

        return ResponseEntity.ok(responseDTO);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteGiftById(@PathVariable Long id){
        giftService.deleteById(id);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    public ResponseEntity<List<GiftResponseDTO>> search(@RequestParam String query){
        List<GiftResponseDTO> returnList = giftService.searchBy(query);

        return ResponseEntity.ok(returnList);
    }
}
