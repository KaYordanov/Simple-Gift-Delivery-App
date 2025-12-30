package com.example.gifts.dto.Delivery;

import com.example.gifts.enums.DeliveryStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateDeliveryStatusRequest {
    @NotNull
    private DeliveryStatus status;
}
