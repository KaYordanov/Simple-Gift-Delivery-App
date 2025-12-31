package com.example.gifts.dto.Gift;

import com.example.gifts.enums.Category;
import com.example.gifts.enums.GiftStatus;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class GiftResponseDTO {
    private Long id;

    private String name;

    private Category category;

    private Integer targetAge;

    private Boolean isWrapped;

    private GiftStatus giftStatus = GiftStatus.PENDING;

    private LocalDateTime createdAt;

    private Long elfId;

    private Long deliveryId;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public Long getElfId() {
        return elfId;
    }

    public void setElfId(Long elfId) {
        this.elfId = elfId;
    }

    public Long getDeliveryId() {
        return deliveryId;
    }

    public void setDeliveryId(Long deliveryId) {
        this.deliveryId = deliveryId;
    }
}
