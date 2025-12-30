package com.example.gifts.dto.Elf;

import com.example.gifts.enums.SkillLevel;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;
import java.util.List;

@Getter
@Setter
public class CreateElfRequestDTO {

    @NotBlank
    @Size(min = 2, max = 40, message = "Gift name between 2 and 40")
    private String name;

    @NotNull
    private SkillLevel skillLevel;

}
