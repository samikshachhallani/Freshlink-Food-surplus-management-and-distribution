
package com.freshlink.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.freshlink.entity.DeliveryTracking;
import com.freshlink.service.DeliveryTrackingService;

@RestController
@RequestMapping("/deliveryTracking")
public class DeliveryTrackingController {

    @Autowired
    private DeliveryTrackingService deliveryTrackingService;

    // Add Delivery Tracking
    @PostMapping
    public DeliveryTracking addDeliveryTracking(
            @RequestBody DeliveryTracking tracking) {
        return deliveryTrackingService.addDeliveryTracking(tracking);
    }

    // Get All Delivery Tracking Records
    @GetMapping
    public List<DeliveryTracking> getAllDeliveryTracking() {
        return deliveryTrackingService.getAllDeliveryTracking();
    }

    // Get Delivery Tracking By ID
    @GetMapping("/{trackingId}")
    public DeliveryTracking getDeliveryTrackingById(
            @PathVariable Long trackingId) {
        return deliveryTrackingService.getDeliveryTrackingById(trackingId);
    }

    // Update Delivery Tracking
    @PutMapping("/{trackingId}")
    public DeliveryTracking updateDeliveryTracking(
            @PathVariable Long trackingId,
            @RequestBody DeliveryTracking tracking) {
        return deliveryTrackingService.updateDeliveryTracking(trackingId, tracking);
    }

    // Delete Delivery Tracking
    @DeleteMapping("/{trackingId}")
    public String deleteDeliveryTracking(@PathVariable Long trackingId) {
        deliveryTrackingService.deleteDeliveryTracking(trackingId);
        return "Delivery Tracking deleted successfully!";
    }
}
