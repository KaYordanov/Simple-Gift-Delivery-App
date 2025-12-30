package com.example.gifts.dto.Delivery;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
public class CreateDeliveryRequestDTO {

    @NotBlank
    @Size(min = 5, max = 120)
    private String address;

    @NotBlank
    private String recipientName;

    @NotNull
    private List<@NotNull Long> giftIds;

    private LocalDateTime estimatedArrival;
}
