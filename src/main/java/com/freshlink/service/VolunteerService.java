
package com.freshlink.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.freshlink.entity.User;
import com.freshlink.entity.Volunteer;
import com.freshlink.repository.UserRepository;
import com.freshlink.repository.VolunteerRepository;

@Service
public class VolunteerService {

    @Autowired
    private VolunteerRepository volunteerRepository;
    @Autowired
    private UserRepository userRepository;

    // Add Volunteer
    public Volunteer addVolunteer(Volunteer volunteer) throws RuntimeException {

        Long userId = volunteer.getUser().getUserId();

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        volunteer.setUser(user);

        return volunteerRepository.save(volunteer);
    }

    // Get All Volunteers
    public List<Volunteer> getAllVolunteers() {
        return volunteerRepository.findAll();
    }

    // Get Volunteer By ID
    public Volunteer getVolunteerById(Long volunteerId) {
        return volunteerRepository.findById(volunteerId)
                .orElseThrow(() -> new RuntimeException("Volunteer not found"));
    }

    // Update Volunteer
    public Volunteer updateVolunteer(Long volunteerId, Volunteer updatedVolunteer) {

        Volunteer existingVolunteer = getVolunteerById(volunteerId);

        existingVolunteer.setAvailability(updatedVolunteer.getAvailability());
        existingVolunteer.setVehicleType(updatedVolunteer.getVehicleType());

        return volunteerRepository.save(existingVolunteer);
    }

    // Delete Volunteer
    public void deleteVolunteer(Long volunteerId) {
        volunteerRepository.deleteById(volunteerId);
    }
}
