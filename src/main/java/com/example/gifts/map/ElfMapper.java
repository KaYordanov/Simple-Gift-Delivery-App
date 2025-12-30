package com.example.gifts.map;

import com.example.gifts.dto.Elf.CreateElfRequestDTO;
import com.example.gifts.dto.Elf.ElfResponseDTO;
import com.example.gifts.entity.Elf;
import com.example.gifts.entity.Gift;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ElfMapper {
    public ElfResponseDTO toDto(Elf elf){
        ElfResponseDTO dto = new ElfResponseDTO();

        List<Long> giftIds = elf.getAssignedGifts()
                .stream()
                .map(Gift::getId)
                .toList();

        dto.setId(elf.getId());
        dto.setName(elf.getName());
        dto.setSkillLevel(elf.getSkillLever());
        dto.setAssignedGiftIds(giftIds);

        return dto;
    }

    public Elf toEntity(CreateElfRequestDTO dto){
        Elf elf = new Elf();

        elf.setName(dto.getName());
        elf.setSkillLever(dto.getSkillLevel());

        return elf;
    }
}
