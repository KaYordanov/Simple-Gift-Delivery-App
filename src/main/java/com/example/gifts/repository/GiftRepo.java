package com.example.gifts.repository;

import com.example.gifts.entity.Gift;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.config.JpaRepositoryConfigExtension;

public interface GiftRepo extends JpaRepository<Gift, Long>, JpaSpecificationExecutor<Gift> {
}
