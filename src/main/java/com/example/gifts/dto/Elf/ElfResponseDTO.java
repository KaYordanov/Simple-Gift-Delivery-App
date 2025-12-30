package com.example.gifts.dto.Elf;

import com.example.gifts.enums.SkillLevel;
import lombok.Getter;
import lombok.Setter;
import java.util.List;

@Getter
@Setter
public class ElfResponseDTO {

    private Long id;
    private String name;
    private SkillLevel skillLevel;
    private List<Long> assignedGiftIds;
}
