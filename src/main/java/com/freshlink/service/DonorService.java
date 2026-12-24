
package com.freshlink.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.freshlink.entity.Donor;
import com.freshlink.repository.DonorRepository;

@Service
public class DonorService {

    @Autowired
    private DonorRepository donorRepository;

    // Add Donor
    public Donor addDonor(Donor donor) {
        return donorRepository.save(donor);
    }

    // Get All Donors
    public List<Donor> getAllDonors() {
        return donorRepository.findAll();
    }

    // Get Donor By ID
    public Donor getDonorById(Long donorId) {
        return donorRepository.findById(donorId)
                .orElseThrow(() -> new RuntimeException("Donor not found"));
    }

    // Update Donor
    public Donor updateDonor(Long donorId, Donor updatedDonor) {

        Donor existingDonor = getDonorById(donorId);

        existingDonor.setOrganizationName(updatedDonor.getOrganizationName());
        existingDonor.setAddress(updatedDonor.getAddress());

        return donorRepository.save(existingDonor);
    }

    // Delete Donor
    public void deleteDonor(Long donorId) {
        donorRepository.deleteById(donorId);
    }
}
