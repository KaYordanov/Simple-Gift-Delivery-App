package com.example.gifts.entity;

import com.example.gifts.enums.Category;
import com.example.gifts.enums.GiftStatus;
import jakarta.persistence.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "gifts")
public class Gift {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Category category;

    @Column(name = "target_age", nullable = false)
    private Integer targetAge;

    @Column(name = "is_wrapped", nullable = false)
    private Boolean isWrapped;

    @Enumerated(EnumType.STRING)
    @Column(name = "gift_status", nullable = false)
    private GiftStatus giftStatus;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "elf_id")
    private Elf elf;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "delivery_id")
    private Delivery delivery;

    public Gift() {
    }

    public Gift(Long id, String name, Category category, Integer targetAge, Boolean isWrapped, GiftStatus giftStatus, LocalDateTime createdAt, Elf elf, Delivery delivery) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.targetAge = targetAge;
        this.isWrapped = isWrapped;
        this.giftStatus = giftStatus;
        this.createdAt = createdAt;
        this.elf = elf;
        this.delivery = delivery;
    }

    @PrePersist
    public void prePersist(){
        if(isWrapped == null){
            isWrapped = false;
        }

        if(createdAt == null){
            createdAt = LocalDateTime.now();
        }

        if(giftStatus == null){
            giftStatus = GiftStatus.PENDING;
        }
    }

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

    public Elf getElf() {
        return elf;
    }

    public void setElf(Elf elf) {
        this.elf = elf;
    }

    public Delivery getDelivery() {
        return delivery;
    }

    public void setDelivery(Delivery delivery) {
        this.delivery = delivery;
    }
}
