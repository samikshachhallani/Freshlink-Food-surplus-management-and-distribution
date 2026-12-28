
package com.freshlink.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.freshlink.entity.Recipient;
import com.freshlink.entity.User;
import com.freshlink.repository.RecipientRepository;
import com.freshlink.repository.UserRepository;

@Service
public class RecipientService {

    @Autowired
    private RecipientRepository recipientRepository;

    @Autowired
    private UserRepository userRepository;

    // Add Recipient
    public Recipient addRecipient(Recipient recipient) {

        Long userId = recipient.getUser().getUserId();

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        recipient.setUser(user);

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

