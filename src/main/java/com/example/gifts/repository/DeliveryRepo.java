package com.example.gifts.repository;

import com.example.gifts.entity.Delivery;
import com.example.gifts.entity.Elf;
import com.example.gifts.entity.Gift;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface DeliveryRepo extends JpaRepository<Delivery, Long>, JpaSpecificationExecutor<Delivery> {
}
