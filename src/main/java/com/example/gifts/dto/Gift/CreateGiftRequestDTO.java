package com.example.gifts.dto.Gift;

import jakarta.validation.constraints.*;
import com.example.gifts.enums.Category;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateGiftRequestDTO {
    @Size(min = 2, max = 50, message = "Gift name between 2 and 50")
    private String name;

    @NotNull(message = "Category required")
    private Category category;

    @NotNull
    @Min(value = 0, message = "Age must be more then 0")
    @Max(value = 99, message = "Age must be less then 99")
    private Integer targetAge;

    private Boolean isWrapped;
}
