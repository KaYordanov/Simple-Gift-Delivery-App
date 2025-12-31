package com.example.gifts.service;

import com.example.gifts.dto.Gift.CreateGiftRequestDTO;
import com.example.gifts.dto.Gift.GiftResponseDTO;
import com.example.gifts.dto.Gift.UpdateGiftRequestDTO;
import com.example.gifts.entity.Gift;
import com.example.gifts.enums.Category;
import com.example.gifts.enums.GiftStatus;
import com.example.gifts.exception.ResourceNotFoundException;
import com.example.gifts.map.GiftMapper;
import com.example.gifts.repository.GiftRepo;
import com.example.gifts.specification.GiftSpecifications;
import com.example.gifts.exception.BadRequestException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class GiftService {
    private final GiftRepo giftRepo;
    private final GiftMapper mapper;


    public GiftService(GiftRepo giftRepo, GiftMapper mapper) {
        this.giftRepo = giftRepo;
        this.mapper = mapper;
    }

    public Page<GiftResponseDTO> getGifts(GiftStatus giftStatus, Category category, Boolean isWrapped, Pageable pageable) {
        Specification<Gift> specification = Specification
                .where(GiftSpecifications.containsStatus(giftStatus))
                .and(GiftSpecifications.containsCategory(category))
                .and(GiftSpecifications.isWrapped(isWrapped));

        Page<Gift> returnedGifts = giftRepo.findAll(specification, pageable);

        Page<GiftResponseDTO>  giftsPage = returnedGifts.map(mapper::toDto);

        return giftsPage;
    }

    public GiftResponseDTO getById(Long id) {

        Gift gift = giftRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Gift with id: " + id + "does not exist"));

        return mapper.toDto(gift);
    }

    public GiftResponseDTO update(Long id, UpdateGiftRequestDTO updateGift) {
        Gift gift = giftRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Gift with id: " + id + "does not exist"));

        gift.setName(updateGift.getName());
        gift.setCategory(updateGift.getCategory());
        gift.setTargetAge(updateGift.getTargetAge());
        gift.setIsWrapped(updateGift.getIsWrapped());
        gift.setGiftStatus(updateGift.getGiftStatus());

        Gift savedGift = giftRepo.save(gift);

        return mapper.toDto(savedGift);
    }

    public GiftResponseDTO create(CreateGiftRequestDTO dto) {
        Gift gift =  mapper.toEntity(dto);

        GiftResponseDTO responseDTO = mapper.toDto(giftRepo.save(gift));

        return responseDTO;
    }

    public GiftResponseDTO wrapGift(Long id) {
        Gift gift = giftRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Gift with id: " + id + " is missing"));

        if(!gift.getIsWrapped()){
            gift.setIsWrapped(true);
        }

        giftRepo.save(gift);

        return mapper.toDto(gift);
    }

    public void deleteById(Long id) {
        Gift gift = giftRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Gift with id: " + id + " is missing"));

        giftRepo.delete(gift);
    }

    @Transactional(readOnly = true)
    public List<GiftResponseDTO> searchBy(String query) {
        if(query == null || query.isBlank()){
            throw new BadRequestException("Query must not be empty");
        }

        List<GiftResponseDTO> responseDTOS = giftRepo.findByNameContainingIgnoreCase(query)
                .stream()
                .map(mapper::toDto)
                .toList();

        return responseDTOS;
    }
}
