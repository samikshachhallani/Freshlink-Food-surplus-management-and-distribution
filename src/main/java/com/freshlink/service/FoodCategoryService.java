package com.freshlink.service;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.freshlink.entity.FoodCategory;
import com.freshlink.repository.FoodCategoryRepository;  

@Service
public class FoodCategoryService {
 
	 @Autowired
	    private FoodCategoryRepository foodCategoryRepository;

	    // Add Category
	    public FoodCategory addCategory(FoodCategory category) {
	        return foodCategoryRepository.save(category);
	    }

	    // Get All Categories
	    public List<FoodCategory> getAllCategories() {
	        return foodCategoryRepository.findAll();
	    }

	    // Get Category By ID
	    public FoodCategory getCategoryById(Long categoryId) {
	        return foodCategoryRepository.findById(categoryId)
	                .orElseThrow(() -> new RuntimeException("Category not found"));
	    }

	    // Update Category
	    public FoodCategory updateCategory(Long categoryId, FoodCategory updatedCategory) {

	        FoodCategory existingCategory = getCategoryById(categoryId);

	        existingCategory.setCategoryName(updatedCategory.getCategoryName());
	        existingCategory.setDescription(updatedCategory.getDescription());

	        return foodCategoryRepository.save(existingCategory);
	    }

	    // Delete Category
	    public void deleteCategory(Long categoryId) {
	        if (!foodCategoryRepository.existsById(categoryId)) {
	            throw new RuntimeException("Category not found");
	        }

	        foodCategoryRepository.deleteById(categoryId);
	    }
}
