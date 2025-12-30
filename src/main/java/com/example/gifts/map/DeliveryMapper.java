package com.example.gifts.map;

import com.example.gifts.dto.Delivery.CreateDeliveryRequestDTO;
import com.example.gifts.dto.Delivery.DeliveryResponseDTO;
import com.example.gifts.entity.Delivery;
import com.example.gifts.entity.Gift;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DeliveryMapper {
    public Delivery toEntity(CreateDeliveryRequestDTO requestDTO, List<Gift> gifts) {
        Delivery deliveryEntity = new Delivery();

        deliveryEntity.setAddress(requestDTO.getAddress());
        deliveryEntity.setRecipientName(requestDTO.getRecipientName());
        deliveryEntity.setEstimatedArrival(requestDTO.getEstimatedArrival());
        deliveryEntity.setGifts(gifts);

        return deliveryEntity;
    }

    public DeliveryResponseDTO toDto(Delivery entity) {
        DeliveryResponseDTO dto = new DeliveryResponseDTO();

        List<Long> giftIds = entity.getGifts()
                .stream()
                .map(Gift::getId)
                .toList();

        dto.setId(entity.getId());
        dto.setAddress(entity.getAddress());
        dto.setDeliveryStatus(entity.getDeliveryStatus());
        dto.setRecipientName(entity.getRecipientName());
        dto.setEstimatedArrival(entity.getEstimatedArrival());
        dto.setGiftIds(giftIds);

        return dto;
    }
}
