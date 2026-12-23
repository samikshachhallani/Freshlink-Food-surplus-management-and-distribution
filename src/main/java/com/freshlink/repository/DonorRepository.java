package com.freshlink.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.freshlink.entity.User;

public interface DonorRepository extends JpaRepository<User, Long> {

}