
package com.freshlink.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.freshlink.entity.Recipient;
import com.freshlink.service.RecipientService;

@RestController
@RequestMapping("/recipients")
public class RecipientController {

    @Autowired
    private RecipientService recipientService;

    @PostMapping
    public Recipient addRecipient(@RequestBody Recipient recipient) {
        return recipientService.addRecipient(recipient);
    }

    @GetMapping
    public List<Recipient> getAllRecipients() {
        return recipientService.getAllRecipients();
    }

    @GetMapping("/{recipientId}")
    public Recipient getRecipientById(@PathVariable Long recipientId) {
        return recipientService.getRecipientById(recipientId);
    }

    @PutMapping("/{recipientId}")
    public Recipient updateRecipient(@PathVariable Long recipientId,
                                     @RequestBody Recipient recipient) {
        return recipientService.updateRecipient(recipientId, recipient);
    }

    @DeleteMapping("/{recipientId}")
    public String deleteRecipient(@PathVariable Long recipientId) {
        recipientService.deleteRecipient(recipientId);
        return "Recipient deleted successfully!";
    }
}
