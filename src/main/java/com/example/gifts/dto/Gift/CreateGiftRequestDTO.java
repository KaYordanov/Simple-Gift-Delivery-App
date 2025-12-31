package com.example.gifts.dto.Gift;

import jakarta.validation.constraints.*;
import com.example.gifts.enums.Category;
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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public Integer getTargetAge() {
        return targetAge;
    }

    public void setTargetAge(Integer targetAge) {
        this.targetAge = targetAge;
    }

    public Boolean getIsWrapped() {
        return isWrapped;
    }

    public void setIsWrapped(Boolean wrapped) {
        isWrapped = wrapped;
    }
}
