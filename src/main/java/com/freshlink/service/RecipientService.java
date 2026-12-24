
package com.freshlink.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.freshlink.entity.Recipient;
import com.freshlink.repository.RecipientRepository;

@Service
public class RecipientService {

    @Autowired
    private RecipientRepository recipientRepository;

    // Add Recipient
    public Recipient addRecipient(Recipient recipient) {
        return recipientRepository.save(recipient);
    }

    // Get All Recipients
    public List<Recipient> getAllRecipients() {
        return recipientRepository.findAll();
    }

    // Get Recipient By ID
    public Recipient getRecipientById(Long recipientId) {
        return recipientRepository.findById(recipientId)
                .orElseThrow(() -> new RuntimeException("Recipient not found"));
    }

    // Update Recipient
    public Recipient updateRecipient(Long recipientId, Recipient updatedRecipient) {

        Recipient existingRecipient = getRecipientById(recipientId);

        existingRecipient.setOrganizationName(updatedRecipient.getOrganizationName());
        existingRecipient.setAddress(updatedRecipient.getAddress());

        return recipientRepository.save(existingRecipient);
    }

    // Delete Recipient
    public void deleteRecipient(Long recipientId) {
        recipientRepository.deleteById(recipientId);
    }
}
