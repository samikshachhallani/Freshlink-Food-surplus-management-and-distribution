package com.freshlink.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.freshlink.entity.Donor;

public interface DonorRepository extends JpaRepository<Donor, Long> {

}