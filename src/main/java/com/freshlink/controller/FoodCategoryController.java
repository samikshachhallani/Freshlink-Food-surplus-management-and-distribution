package com.freshlink.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.freshlink.entity.FoodCategory;
import com.freshlink.service.FoodCategoryService;

@RestController
@RequestMapping("/foodCategories") 

public class FoodCategoryController { 
	

    @Autowired
    private FoodCategoryService foodCategoryService;

    // Add Category
    @PostMapping
    public FoodCategory addCategory(@RequestBody FoodCategory category) {
        return foodCategoryService.addCategory(category);
    }

    // Get All Categories
    @GetMapping
    public List<FoodCategory> getAllCategories() {
        return foodCategoryService.getAllCategories();
    }

    // Get Category By ID
    @GetMapping("/{categoryId}")
    public FoodCategory getCategoryById(@PathVariable Long categoryId) {
        return foodCategoryService.getCategoryById(categoryId);
    }

    // Update Category
    @PutMapping("/{categoryId}")
    public FoodCategory updateCategory(
            @PathVariable Long categoryId,
            @RequestBody FoodCategory category) {
        return foodCategoryService.updateCategory(categoryId, category);
    }

    // Delete Category
    @DeleteMapping("/{categoryId}")
    public String deleteCategory(@PathVariable Long categoryId) {
        foodCategoryService.deleteCategory(categoryId);
        return "Category deleted successfully!";
    }

}
