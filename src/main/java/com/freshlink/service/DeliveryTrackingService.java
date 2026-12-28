
package com.freshlink.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.freshlink.entity.Delivery;
import com.freshlink.entity.DeliveryTracking;
import com.freshlink.repository.DeliveryRepository;
import com.freshlink.repository.DeliveryTrackingRepository;

@Service
public class DeliveryTrackingService {

    @Autowired
    private DeliveryTrackingRepository deliveryTrackingRepository;

    @Autowired
    private DeliveryRepository deliveryRepository;

    // Add Delivery Tracking
    public DeliveryTracking addDeliveryTracking(DeliveryTracking tracking) {

        Long deliveryId = tracking.getDelivery().getDeliveryId();

        Delivery delivery = deliveryRepository.findById(deliveryId)
                .orElseThrow(() -> new RuntimeException("Delivery not found"));

        tracking.setDelivery(delivery);

        return deliveryTrackingRepository.save(tracking);
    }

    // Get All Delivery Tracking Records
    public List<DeliveryTracking> getAllDeliveryTracking() {
        return deliveryTrackingRepository.findAll();
    }

    // Get Delivery Tracking By ID
    public DeliveryTracking getDeliveryTrackingById(Long trackingId) {
        return deliveryTrackingRepository.findById(trackingId)
                .orElseThrow(() -> new RuntimeException("Delivery Tracking not found"));
    }

    // Update Delivery Tracking
    public DeliveryTracking updateDeliveryTracking(
            Long trackingId, DeliveryTracking updatedTracking) {

        DeliveryTracking existingTracking = getDeliveryTrackingById(trackingId);

        existingTracking.setLocation(updatedTracking.getLocation());
        existingTracking.setUpdateTime(updatedTracking.getUpdateTime());
        existingTracking.setRemarks(updatedTracking.getRemarks());
        existingTracking.setDeliveryStatus(updatedTracking.getDeliveryStatus());

        return deliveryTrackingRepository.save(existingTracking);
    }

    // Delete Delivery Tracking
    public void deleteDeliveryTracking(Long trackingId) {
        deliveryTrackingRepository.deleteById(trackingId);
    }
}
