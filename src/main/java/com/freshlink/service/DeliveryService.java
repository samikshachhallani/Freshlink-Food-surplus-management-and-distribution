package com.freshlink.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.freshlink.entity.Delivery;
import com.freshlink.entity.DonationRequest;
import com.freshlink.entity.Volunteer;

import com.freshlink.repository.DeliveryRepository;
import com.freshlink.repository.DonationRequestRepository;
import com.freshlink.repository.VolunteerRepository;

@Service
public class DeliveryService {
	 @Autowired
	    private DeliveryRepository deliveryRepository;

	    @Autowired
	    private DonationRequestRepository donationRequestRepository;

	    @Autowired
	    private VolunteerRepository volunteerRepository;

	    // Add Delivery
	    public Delivery addDelivery(Delivery delivery) {

	        Long requestId = delivery.getRequest().getRequestId();
	        Long volunteerId = delivery.getVolunteer().getVolunteerId();

	        DonationRequest request = donationRequestRepository.findById(requestId)
	                .orElseThrow(() -> new RuntimeException("Donation Request not found"));

	        Volunteer volunteer = volunteerRepository.findById(volunteerId)
	                .orElseThrow(() -> new RuntimeException("Volunteer not found"));

	        delivery.setRequest(request);
	        delivery.setVolunteer(volunteer);

	        return deliveryRepository.save(delivery);
	    }

	    // Get All Deliveries
	    public List<Delivery> getAllDeliveries() {
	        return deliveryRepository.findAll();
	    }

	    // Get Delivery By ID
	    public Delivery getDeliveryById(Long deliveryId) {
	        return deliveryRepository.findById(deliveryId)
	                .orElseThrow(() -> new RuntimeException("Delivery not found"));
	    }

	    // Update Delivery
	    public Delivery updateDelivery(Long deliveryId, Delivery updatedDelivery) {

	        Delivery existingDelivery = getDeliveryById(deliveryId);

	        existingDelivery.setAssignedDate(updatedDelivery.getAssignedDate());
	        existingDelivery.setPickupTime(updatedDelivery.getPickupTime());
	        existingDelivery.setDeliveredTime(updatedDelivery.getDeliveredTime());
	        existingDelivery.setStatus(updatedDelivery.getStatus());

	        return deliveryRepository.save(existingDelivery);
	    }

	    // Delete Delivery
	    public void deleteDelivery(Long deliveryId) {
	        deliveryRepository.deleteById(deliveryId);
	    }
}
