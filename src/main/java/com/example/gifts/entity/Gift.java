package com.example.gifts.entity;

import com.example.gifts.enums.Category;
import com.example.gifts.enums.GiftStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDate;

@Entity
@Table(name = "gifts")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Gift {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Category category;

    @Column(nullable = false)
    private Integer targetAge;

    @Column(nullable = false)
    private Boolean isWrapped = false;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private GiftStatus giftStatus = GiftStatus.PENDING;

    @Column(updatable = false)
    private LocalDate createdAt = LocalDate.now();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "elf_id")
    private Elf elf;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "delivery_id")
    private Delivery delivery;
}
