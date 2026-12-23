package com.freshlink.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.freshlink.entity.SurplusFood;

public interface DeliveryRepository extends JpaRepository<SurplusFood, Long> {
}