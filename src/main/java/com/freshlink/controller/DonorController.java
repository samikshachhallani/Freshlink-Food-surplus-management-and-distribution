
package com.freshlink.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.freshlink.entity.Donor;
import com.freshlink.service.DonorService;

@RestController
@RequestMapping("/donors")
public class DonorController {

    @Autowired
    private DonorService donorService;

    // Add Donor
    @PostMapping
    public Donor addDonor(@RequestBody Donor donor) {
        return donorService.addDonor(donor);
    }

    // Get All Donors
    @GetMapping
    public List<Donor> getAllDonors() {
        return donorService.getAllDonors();
    }

    // Get Donor By ID
    @GetMapping("/{donorId}")
    public Donor getDonorById(@PathVariable Long donorId) {
        return donorService.getDonorById(donorId);
    }

    // Update Donor
    @PutMapping("/{donorId}")
    public Donor updateDonor(@PathVariable Long donorId,
                             @RequestBody Donor donor) {
        return donorService.updateDonor(donorId, donor);
    }

    // Delete Donor
    @DeleteMapping("/{donorId}")
    public String deleteDonor(@PathVariable Long donorId) {
        donorService.deleteDonor(donorId);
        return "Donor deleted successfully!";
    }
}
