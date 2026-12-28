package com.freshlink.service; 
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.freshlink.entity.DonationRequest;
import com.freshlink.entity.SurplusFood;
import com.freshlink.entity.Recipient;
import com.freshlink.repository.DonationRequestRepository;
import com.freshlink.repository.SurplusFoodRepository;
import com.freshlink.repository.RecipientRepository;

@Service

public class DonationRequestService {
	@Autowired
    private DonationRequestRepository donationRequestRepository;

    @Autowired
    private SurplusFoodRepository surplusFoodRepository;

    @Autowired
    private RecipientRepository recipientRepository;

    // Add Donation Request
    public DonationRequest addDonationRequest(DonationRequest request) {

        Long foodId = request.getFood().getFoodId();
        Long recipientId = request.getRecipient().getRecipientId();

        SurplusFood food = surplusFoodRepository.findById(foodId)
                .orElseThrow(() -> new RuntimeException("Surplus Food not found"));

        Recipient recipient = recipientRepository.findById(recipientId)
                .orElseThrow(() -> new RuntimeException("Recipient not found"));

        request.setFood(food);
        request.setRecipient(recipient);

        return donationRequestRepository.save(request);
    }

    // Get All Donation Requests
    public List<DonationRequest> getAllDonationRequests() {
        return donationRequestRepository.findAll();
    }

    // Get Donation Request By ID
    public DonationRequest getDonationRequestById(Long requestId) {
        return donationRequestRepository.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Donation Request not found"));
    }

    // Update Donation Request
    public DonationRequest updateDonationRequest(
            Long requestId, DonationRequest updatedRequest) {

        DonationRequest existingRequest = getDonationRequestById(requestId);

        existingRequest.setRequestedQuantity(updatedRequest.getRequestedQuantity());
        existingRequest.setStatus(updatedRequest.getStatus());

        return donationRequestRepository.save(existingRequest);
    }

    // Delete Donation Request
    public void deleteDonationRequest(Long requestId) {
        donationRequestRepository.deleteById(requestId);
    }
}
