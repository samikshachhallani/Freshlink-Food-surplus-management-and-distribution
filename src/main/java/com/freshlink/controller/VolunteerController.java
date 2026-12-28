
package com.freshlink.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.freshlink.entity.Volunteer;
import com.freshlink.service.VolunteerService;

@RestController
@RequestMapping("/volunteers")
public class VolunteerController {

    @Autowired
    private VolunteerService volunteerService;

    // Add Volunteer
    @PostMapping
    public Volunteer addVolunteer(@RequestBody Volunteer volunteer) {
        return volunteerService.addVolunteer(volunteer);
    }

    // Get All Volunteers
    @GetMapping
    public List<Volunteer> getAllVolunteers() {
        return volunteerService.getAllVolunteers();
    }

    // Get Volunteer By ID
    @GetMapping("/{volunteerId}")
    public Volunteer getVolunteerById(@PathVariable Long volunteerId) {
        return volunteerService.getVolunteerById(volunteerId);
    }

    // Update Volunteer
    @PutMapping("/{volunteerId}")
    public Volunteer updateVolunteer(@PathVariable Long volunteerId,
                                     @RequestBody Volunteer volunteer) {
        return volunteerService.updateVolunteer(volunteerId, volunteer);
    }

    // Delete Volunteer
    @DeleteMapping("/{volunteerId}")
    public String deleteVolunteer(@PathVariable Long volunteerId) {
        volunteerService.deleteVolunteer(volunteerId);
        return "Volunteer deleted successfully!";
    }
}
