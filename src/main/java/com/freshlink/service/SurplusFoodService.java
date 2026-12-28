package com.freshlink.service; 

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.freshlink.entity.SurplusFood;
import com.freshlink.entity.Donor;
import com.freshlink.entity.FoodCategory;

import com.freshlink.repository.SurplusFoodRepository;
import com.freshlink.repository.DonorRepository;
import com.freshlink.repository.FoodCategoryRepository;

@Service

public class SurplusFoodService {
	 @Autowired
	    private SurplusFoodRepository surplusFoodRepository;

	    @Autowired
	    private DonorRepository donorRepository;

	    @Autowired
	    private FoodCategoryRepository foodCategoryRepository;

	    // Add Surplus Food
	    public SurplusFood addSurplusFood(SurplusFood food) {

	        Long donorId = food.getDonor().getDonorId();
	        Long categoryId = food.getCategory().getCategoryId();

	        Donor donor = donorRepository.findById(donorId)
	                .orElseThrow(() -> new RuntimeException("Donor not found"));

	        FoodCategory category = foodCategoryRepository.findById(categoryId)
	                .orElseThrow(() -> new RuntimeException("Category not found"));

	        food.setDonor(donor);
	        food.setCategory(category);

	        return surplusFoodRepository.save(food);
	    }

	    // Get All Surplus Food
	    public List<SurplusFood> getAllSurplusFood() {
	        return surplusFoodRepository.findAll();
	    }

	    // Get Surplus Food By ID
	    public SurplusFood getSurplusFoodById(Long foodId) {
	        return surplusFoodRepository.findById(foodId)
	                .orElseThrow(() -> new RuntimeException("Food not found"));
	    }

	    // Update Surplus Food
	    public SurplusFood updateSurplusFood(Long foodId, SurplusFood updatedFood) {

	        SurplusFood existingFood = getSurplusFoodById(foodId);

	        existingFood.setFoodName(updatedFood.getFoodName());
	        existingFood.setDescription(updatedFood.getDescription());
	        existingFood.setQuantity(updatedFood.getQuantity());
	        existingFood.setUnit(updatedFood.getUnit());
	        existingFood.setPreparedDate(updatedFood.getPreparedDate());
	        existingFood.setExpiryDate(updatedFood.getExpiryDate());
	        existingFood.setPickupAddress(updatedFood.getPickupAddress());
	        existingFood.setStatus(updatedFood.getStatus());

	        return surplusFoodRepository.save(existingFood);
	    }

	    // Delete Surplus Food
	    public void deleteSurplusFood(Long foodId) {

	        if (!surplusFoodRepository.existsById(foodId)) {
	            throw new RuntimeException("Food not found");
	        }

	        surplusFoodRepository.deleteById(foodId);
	    }
}
