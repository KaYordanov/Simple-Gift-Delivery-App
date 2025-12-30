package com.example.gifts.controller;

import com.example.gifts.dto.Delivery.CreateDeliveryRequestDTO;
import com.example.gifts.dto.Delivery.DeliveryResponseDTO;
import com.example.gifts.dto.Delivery.UpdateDeliveryStatusRequest;
import com.example.gifts.enums.DeliveryStatus;
import com.example.gifts.enums.GiftStatus;
import com.example.gifts.service.DeliveryService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/deliveries")
public class DeliveryController {
    private final DeliveryService deliveryService;

    public DeliveryController(DeliveryService deliveryService) {
        this.deliveryService = deliveryService;
    }

    @PostMapping
    public ResponseEntity<DeliveryResponseDTO> createDelivery(@Valid @RequestBody CreateDeliveryRequestDTO requestDTO){
        DeliveryResponseDTO responseDTO = deliveryService.create(requestDTO);

        return ResponseEntity
                .created(URI.create("/api/deliveries/" + responseDTO.getId()))
                .body(responseDTO);
    }

    @GetMapping
    public ResponseEntity<List<DeliveryResponseDTO>> getDeliveries(
            @RequestParam (required = false) DeliveryStatus deliveryStatusStatus,
            @RequestParam (required = false) String recipientName){

        List<DeliveryResponseDTO> responseDTOS = deliveryService.get(deliveryStatusStatus, recipientName);

        return ResponseEntity.ok(responseDTOS);
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<DeliveryResponseDTO> updateStatus(@PathVariable Long id,
                                                            @Valid @RequestBody UpdateDeliveryStatusRequest updateRequest){

        DeliveryResponseDTO responseDTO = deliveryService.updateStatus(id, updateRequest);

        return ResponseEntity.ok(responseDTO);
    }
}
