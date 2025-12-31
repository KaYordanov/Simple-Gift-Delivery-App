package com.example.gifts.map;

import com.example.gifts.dto.Gift.CreateGiftRequestDTO;
import com.example.gifts.dto.Gift.GiftResponseDTO;
import com.example.gifts.dto.Gift.UpdateGiftRequestDTO;
import com.example.gifts.entity.Gift;
import org.springframework.stereotype.Component;

@Component
public class GiftMapper {
    public GiftResponseDTO toDto (Gift gift){
        GiftResponseDTO responseDTO = new GiftResponseDTO();
        responseDTO.setId(gift.getId());
        responseDTO.setName(gift.getName());
        responseDTO.setCategory(gift.getCategory());
        responseDTO.setTargetAge(gift.getTargetAge());
        responseDTO.setIsWrapped(gift.getIsWrapped());
        responseDTO.setGiftStatus(gift.getGiftStatus());
        responseDTO.setCreatedAt(gift.getCreatedAt());
        responseDTO.setElfId(gift.getElf() == null ? null : gift.getElf().getId());
        responseDTO.setDeliveryId(gift.getDelivery() == null ? null : gift.getDelivery().getId());

        return responseDTO;
    }

    public Gift toEntity (CreateGiftRequestDTO dto){
        Gift gift = new Gift();

        gift.setName(dto.getName());
        gift.setCategory(dto.getCategory());
        gift.setTargetAge(dto.getTargetAge());
        gift.setIsWrapped(dto.getIsWrapped());

        return gift;
    }

    public Gift toEntity (UpdateGiftRequestDTO dto){
        Gift gift = new Gift();

        gift.setName(dto.getName());
        gift.setCategory(dto.getCategory());
        gift.setTargetAge(dto.getTargetAge());
        gift.setIsWrapped(dto.getIsWrapped());
        gift.setGiftStatus(dto.getGiftStatus());

        return gift;
    }
}
