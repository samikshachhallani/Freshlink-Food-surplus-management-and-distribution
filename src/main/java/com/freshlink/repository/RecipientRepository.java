package com.freshlink.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.freshlink.entity.Recipient;

public interface RecipientRepository extends JpaRepository<Recipient, Long> {

}