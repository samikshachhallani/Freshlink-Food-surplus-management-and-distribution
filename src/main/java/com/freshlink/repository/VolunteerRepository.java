package com.freshlink.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.freshlink.entity.User;
import com.freshlink.entity.Volunteer;

public interface VolunteerRepository extends JpaRepository<Volunteer, Long> {

}