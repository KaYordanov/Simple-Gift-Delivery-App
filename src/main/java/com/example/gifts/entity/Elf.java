package com.example.gifts.entity;

import com.example.gifts.enums.SkillLevel;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "elves")
public class Elf {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 40)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(name = "skill_level", nullable = false)
    private SkillLevel skillLevel;

    @OneToMany(mappedBy = "elf", fetch = FetchType.LAZY)
    private List<Gift> assignedGifts = new ArrayList<>();

    public Elf() {
    }

    public Elf(Long id, String name, SkillLevel skillLevel, List<Gift> assignedGifts) {
        this.id = id;
        this.name = name;
        this.skillLevel = skillLevel;
        this.assignedGifts = assignedGifts;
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

    public SkillLevel getSkillLevel() {
        return skillLevel;
    }

    public void setSkillLevel(SkillLevel skillLever) {
        this.skillLevel = skillLever;
    }

    public List<Gift> getAssignedGifts() {
        return assignedGifts;
    }

    public void setAssignedGifts(List<Gift> assignedGifts) {
        this.assignedGifts = assignedGifts;
    }
}
