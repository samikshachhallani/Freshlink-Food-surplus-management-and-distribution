package com.freshlink.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.freshlink.entity.DonationRequest;
import com.freshlink.service.DonationRequestService;

@RestController
@RequestMapping("/donationRequests")

public class DonationRequestController {
	 @Autowired
	    private DonationRequestService donationRequestService;

	    @PostMapping
	    public DonationRequest addDonationRequest(@RequestBody DonationRequest request) {
	        return donationRequestService.addDonationRequest(request);
	    }

	    @GetMapping
	    public List<DonationRequest> getAllDonationRequests() {
	        return donationRequestService.getAllDonationRequests();
	    }

	    @GetMapping("/{requestId}")
	    public DonationRequest getDonationRequestById(@PathVariable Long requestId) {
	        return donationRequestService.getDonationRequestById(requestId);
	    }

	    @PutMapping("/{requestId}")
	    public DonationRequest updateDonationRequest(
	            @PathVariable Long requestId,
	            @RequestBody DonationRequest request) {
	        return donationRequestService.updateDonationRequest(requestId, request);
	    }

	    @DeleteMapping("/{requestId}")
	    public String deleteDonationRequest(@PathVariable Long requestId) {
	        donationRequestService.deleteDonationRequest(requestId);
	        return "Donation Request deleted successfully!";
	    }
}
