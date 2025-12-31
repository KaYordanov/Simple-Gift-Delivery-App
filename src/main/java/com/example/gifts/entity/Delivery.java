package com.example.gifts.entity;

import com.example.gifts.enums.DeliveryStatus;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "deliveries")
public class Delivery {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String address;

    @Column(name = "recipient_name", nullable = false, length = 50)
    private String recipientName;

    @OneToMany(mappedBy = "delivery", fetch = FetchType.LAZY)
    private List<Gift> gifts = new ArrayList<>();

    @Enumerated(EnumType.STRING)
    @Column(name = "delivery_status", nullable = false)
    private DeliveryStatus deliveryStatus;

    @Column(name = "estimated_arrival")
    private LocalDateTime estimatedArrival;

    public Delivery() {
    }

    public Delivery(Long id, String address, String recipientName, List<Gift> gifts, DeliveryStatus deliveryStatus, LocalDateTime estimatedArrival) {
        this.id = id;
        this.address = address;
        this.recipientName = recipientName;
        this.gifts = gifts;
        this.deliveryStatus = deliveryStatus;
        this.estimatedArrival = estimatedArrival;
    }

    @PrePersist
    public void prePersist() {
        if (deliveryStatus == null) {
            deliveryStatus = DeliveryStatus.PLANNED;
        }
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getRecipientName() {
        return recipientName;
    }

    public void setRecipientName(String recipientName) {
        this.recipientName = recipientName;
    }

    public List<Gift> getGifts() {
        return gifts;
    }

    public void setGifts(List<Gift> gifts) {
        this.gifts = gifts;
    }

    public DeliveryStatus getDeliveryStatus() {
        return deliveryStatus;
    }

    public void setDeliveryStatus(DeliveryStatus deliveryStatus) {
        this.deliveryStatus = deliveryStatus;
    }

    public LocalDateTime getEstimatedArrival() {
        return estimatedArrival;
    }

    public void setEstimatedArrival(LocalDateTime estimatedArrival) {
        this.estimatedArrival = estimatedArrival;
    }
}
