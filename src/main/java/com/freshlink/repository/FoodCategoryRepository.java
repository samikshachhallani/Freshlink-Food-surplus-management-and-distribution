package com.freshlink.repository; 
import org.springframework.data.jpa.repository.JpaRepository;
import com.freshlink.entity.FoodCategory;

import org.springframework.data.jpa.repository.JpaRepository;
import com.freshlink.entity.User;

public interface FoodCategoryRepository extends JpaRepository<FoodCategory, Long> {

}