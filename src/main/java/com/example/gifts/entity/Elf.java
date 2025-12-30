package com.example.gifts.entity;

import com.example.gifts.enums.SkillLevel;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "elves")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Elf {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 40)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SkillLevel skillLever;

    @OneToMany(mappedBy = "elf", fetch = FetchType.LAZY)
    private List<Gift> assignedGifts = new ArrayList<>();
}
