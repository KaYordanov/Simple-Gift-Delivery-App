package com.example.gifts.repository;

import com.example.gifts.entity.Elf;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ElfRepo extends JpaRepository<Elf, Long> {
}
