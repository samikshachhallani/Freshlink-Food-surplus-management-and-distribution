package com.freshlink.controller;
 
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.freshlink.entity.SurplusFood;
import com.freshlink.service.SurplusFoodService;

@RestController
@RequestMapping("/surplusFood")
public class SurplusFoodController {
	  @Autowired
	    private SurplusFoodService surplusFoodService;

	    // Add Surplus Food
	    @PostMapping
	    public SurplusFood addSurplusFood(@RequestBody SurplusFood food) {
	        return surplusFoodService.addSurplusFood(food);
	    }

	    // Get All Surplus Food
	    @GetMapping
	    public List<SurplusFood> getAllSurplusFood() {
	        return surplusFoodService.getAllSurplusFood();
	    }

	    // Get Surplus Food By ID
	    @GetMapping("/{foodId}")
	    public SurplusFood getSurplusFoodById(@PathVariable Long foodId) {
	        return surplusFoodService.getSurplusFoodById(foodId);
	    }

	    // Update Surplus Food
	    @PutMapping("/{foodId}")
	    public SurplusFood updateSurplusFood(
	            @PathVariable Long foodId,
	            @RequestBody SurplusFood food) {

	        return surplusFoodService.updateSurplusFood(foodId, food);
	    }

	    // Delete Surplus Food
	    @DeleteMapping("/{foodId}")
	    public String deleteSurplusFood(@PathVariable Long foodId) {
	        surplusFoodService.deleteSurplusFood(foodId);
	        return "Surplus food deleted successfully!";
	    }
}
