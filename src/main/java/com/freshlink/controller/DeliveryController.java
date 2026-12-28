
package com.freshlink.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.freshlink.entity.Delivery;
import com.freshlink.service.DeliveryService;

@RestController
@RequestMapping("/deliveries")
public class DeliveryController {

    @Autowired
    private DeliveryService deliveryService;

    // Add Delivery
    @PostMapping
    public Delivery addDelivery(@RequestBody Delivery delivery) {
        return deliveryService.addDelivery(delivery);
    }

    // Get All Deliveries
    @GetMapping
    public List<Delivery> getAllDeliveries() {
        return deliveryService.getAllDeliveries();
    }

    // Get Delivery By ID
    @GetMapping("/{deliveryId}")
    public Delivery getDeliveryById(@PathVariable Long deliveryId) {
        return deliveryService.getDeliveryById(deliveryId);
    }

    // Update Delivery
    @PutMapping("/{deliveryId}")
    public Delivery updateDelivery(
            @PathVariable Long deliveryId,
            @RequestBody Delivery delivery) {
        return deliveryService.updateDelivery(deliveryId, delivery);
    }

    // Delete Delivery
    @DeleteMapping("/{deliveryId}")
    public String deleteDelivery(@PathVariable Long deliveryId) {
        deliveryService.deleteDelivery(deliveryId);
        return "Delivery deleted successfully!";
    }
}
