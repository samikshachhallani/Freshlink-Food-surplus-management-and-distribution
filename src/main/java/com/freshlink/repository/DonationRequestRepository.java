package com.freshlink.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.freshlink.entity.SurplusFood;

public interface DonationRequestRepository extends JpaRepository<SurplusFood, Long> {
}