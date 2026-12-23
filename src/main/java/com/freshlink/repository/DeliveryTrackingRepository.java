package com.freshlink.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.freshlink.entity.SurplusFood;

public interface DeliveryTrackingRepository extends JpaRepository<SurplusFood, Long> {
}