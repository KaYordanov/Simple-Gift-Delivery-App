package com.example.gifts.dto.Delivery;

import com.example.gifts.entity.Gift;
import com.example.gifts.enums.DeliveryStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class DeliveryResponseDTO {
    private Long id;
    private String address;
    private String recipientName;
    private List<Long> giftIds;
    private DeliveryStatus deliveryStatus;
    private LocalDateTime estimatedArrival;
}
