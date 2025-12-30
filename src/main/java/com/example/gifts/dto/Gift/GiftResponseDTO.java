package com.example.gifts.dto.Gift;

import com.example.gifts.entity.Delivery;
import com.example.gifts.entity.Elf;
import com.example.gifts.enums.Category;
import com.example.gifts.enums.GiftStatus;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class GiftResponseDTO {
    private Long id;

    private String name;

    private Category category;

    private Integer targetAge;

    private Boolean isWrapped;

    private GiftStatus giftStatus = GiftStatus.PENDING;

    private LocalDate createdAt;

    private Long elfId;

    private Long deliveryId;
}
