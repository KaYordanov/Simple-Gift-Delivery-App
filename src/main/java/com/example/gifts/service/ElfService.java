package com.example.gifts.service;

import com.example.gifts.dto.Elf.CreateElfRequestDTO;
import com.example.gifts.dto.Elf.ElfResponseDTO;
import com.example.gifts.entity.Elf;
import com.example.gifts.entity.Gift;
import com.example.gifts.enums.GiftStatus;
import com.example.gifts.exception.StatusConflictException;
import com.example.gifts.exception.ResourceNotFoundException;
import com.example.gifts.map.ElfMapper;
import com.example.gifts.repository.ElfRepo;
import com.example.gifts.repository.GiftRepo;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequestMapping("/api/elves")
public class ElfService {
    private final ElfRepo elfRepo;
    private final GiftRepo giftRepo;
    private final ElfMapper mapper;

    public ElfService(ElfRepo elfRepo, GiftRepo giftRepo, ElfMapper mapper) {
        this.elfRepo = elfRepo;
        this.giftRepo = giftRepo;
        this.mapper = mapper;
    }

    public ElfResponseDTO create(CreateElfRequestDTO dto) {
        Elf elf = mapper.toEntity(dto);

        return mapper.toDto(elfRepo.save(elf));
    }

    @Transactional(readOnly = true)
    public List<ElfResponseDTO> getAll() {
        List<Elf> list = elfRepo.findAll();

        List<ElfResponseDTO> dtos = list
                .stream()
                .map(mapper::toDto)
                .toList();

        return dtos;
    }

    public ElfResponseDTO getById(Long id) {
        ElfResponseDTO dto = mapper.toDto(elfRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Elf with id: " + id + "does not exist")));

        return dto;
    }

    public void delete(Long id) {
        Elf elf = elfRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Elf with id: " + id + "does not exist"));

        elfRepo.delete(elf);
    }

    @Transactional(readOnly = true)
    public ElfResponseDTO assign(Long elfId, Long giftId) {
        Elf elf = elfRepo.findById(elfId).orElseThrow(() -> new ResourceNotFoundException("Elf with id: " + elfId + "does not exist"));
        Gift gift = giftRepo.findById(giftId).orElseThrow(() -> new ResourceNotFoundException("Gift with id: " + giftId + "does not exist"));

        if(gift.getGiftStatus() == GiftStatus.DELIVERED){
            throw new StatusConflictException("Gift is delivered");
        }

        gift.setElf(elf);
        elf.getAssignedGifts().add(gift);

        giftRepo.save(gift);
        elfRepo.save(elf);

        return mapper.toDto(elf);
    }
}
