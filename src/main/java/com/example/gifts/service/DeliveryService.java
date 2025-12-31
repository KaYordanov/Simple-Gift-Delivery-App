package com.example.gifts.service;

import com.example.gifts.dto.Delivery.CreateDeliveryRequestDTO;
import com.example.gifts.dto.Delivery.DeliveryResponseDTO;
import com.example.gifts.dto.Delivery.UpdateDeliveryStatusRequest;
import com.example.gifts.entity.Delivery;
import com.example.gifts.entity.Gift;
import com.example.gifts.enums.DeliveryStatus;
import com.example.gifts.enums.GiftStatus;
import com.example.gifts.exception.ResourceNotFoundException;
import com.example.gifts.exception.StatusConflictException;
import com.example.gifts.map.DeliveryMapper;
import com.example.gifts.repository.DeliveryRepo;
import com.example.gifts.repository.GiftRepo;
import com.example.gifts.specification.DeliverySpecifications;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DeliveryService {
    private final DeliveryRepo deliveryRepo;
    private final GiftRepo giftRepo;
    private final DeliveryMapper mapper;

    public DeliveryService(DeliveryRepo deliveryRepo, GiftRepo giftRepo, DeliveryMapper mapper) {
        this.deliveryRepo = deliveryRepo;
        this.giftRepo = giftRepo;
        this.mapper = mapper;
    }

    @Transactional
    public DeliveryResponseDTO create(CreateDeliveryRequestDTO requestDTO) {
        List<Gift> gifts = new ArrayList<>();

        for (var id : requestDTO.getGiftIds()){
            Gift gift = giftRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Gift with id: " + id + "does not exist"));

            if(gift.getGiftStatus() == GiftStatus.READY || gift.getGiftStatus() == GiftStatus.LOADED){
                gift.setGiftStatus(GiftStatus.LOADED);
                gifts.add(gift);
            } else {
                throw new StatusConflictException("Gift with id: " + id + " has an invalid status");
            }
        }

        Delivery delivery = mapper.toEntity(requestDTO, gifts);

        Delivery savedDelivery = deliveryRepo.save(delivery);

        for (var gift : gifts){
            gift.setDelivery(savedDelivery);
        }

        giftRepo.saveAll(gifts);

        return mapper.toDto(savedDelivery);
    }

    @Transactional(readOnly = true)
    public List<DeliveryResponseDTO> get(DeliveryStatus deliveryStatusStatus, String recipientName) {
        Specification<Delivery> specification = Specification
                .where(DeliverySpecifications.containsStatus(deliveryStatusStatus))
                .and(DeliverySpecifications.containsName(recipientName));

        List<Delivery> deliveries = deliveryRepo.findAll(specification);

        List<DeliveryResponseDTO> responseDTOS = deliveries
                .stream()
                .map(mapper::toDto)
                .toList();

        return responseDTOS;
    }

    @Transactional
    public DeliveryResponseDTO updateStatus(Long id, UpdateDeliveryStatusRequest updateRequest) {
        Delivery delivery = deliveryRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Gift with id: " + id + "does not exist"));

        DeliveryStatus currentStatus = delivery.getDeliveryStatus();

        if (!validateStatus(currentStatus, updateRequest.getStatus())){
            throw new StatusConflictException("Invalid status transition. Current status: " + currentStatus + ". New status: " + updateRequest.getStatus());
        }

        delivery.setDeliveryStatus(updateRequest.getStatus());

        if(updateRequest.getStatus() == DeliveryStatus.DELIVERED){
            delivery.getGifts().forEach(g -> g.setGiftStatus(GiftStatus.DELIVERED));
        }

        return mapper.toDto(delivery);
    }

    private boolean validateStatus(DeliveryStatus currentStatus, DeliveryStatus newStatus) {

        switch (currentStatus){
            case PLANNED:
                return newStatus == DeliveryStatus.IN_TRANSIT;

            case IN_TRANSIT:
                return newStatus == DeliveryStatus.DELIVERED || newStatus == DeliveryStatus.FAILED;

            case DELIVERED, FAILED:
                return false;

            default:
                return false;
        }
    }
}
