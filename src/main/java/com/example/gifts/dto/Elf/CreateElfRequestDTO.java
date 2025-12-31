package com.example.gifts.dto.Elf;

import com.example.gifts.enums.SkillLevel;
import jakarta.validation.constraints.*;

public class CreateElfRequestDTO {

    @NotBlank
    @Size(min = 2, max = 40, message = "Gift name between 2 and 40")
    private String name;

    @NotNull
    private SkillLevel skillLevel;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public SkillLevel getSkillLevel() {
        return skillLevel;
    }

    public void setSkillLevel(SkillLevel skillLevel) {
        this.skillLevel = skillLevel;
    }
}
