package com.example.gifts.dto.Gift;

import com.example.gifts.enums.Category;
import com.example.gifts.enums.GiftStatus;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class UpdateGiftRequestDTO {
    @Size(min = 2, max = 50, message = "Gift name between 2 and 50")
    private String name;

    @NotNull(message = "Category required")
    private Category category;

    @NotNull
    @Min(value = 0, message = "Age must be more then 0")
    @Max(value = 99, message = "Age must be less then 99")
    private Integer targetAge;

    @NotNull
    private Boolean isWrapped;

    @NotNull
    private GiftStatus giftStatus;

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

    public GiftStatus getGiftStatus() {
        return giftStatus;
    }

    public void setGiftStatus(GiftStatus giftStatus) {
        this.giftStatus = giftStatus;
    }
}
