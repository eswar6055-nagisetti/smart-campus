package com.campus.service;

import com.campus.entity.Event;
import com.campus.entity.Registration;
import com.campus.entity.User;
import com.campus.repository.RegistrationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class RegistrationService {
    @Autowired
    private RegistrationRepository registrationRepository;

    @Transactional
    public Registration registerForEvent(User user, Event event) throws Exception {
        if (registrationRepository.existsByUserIdAndEventId(user.getId(), event.getId())) {
            throw new Exception("You are already registered for this event.");
        }
        long currentRegistrations = registrationRepository.countByEventId(event.getId());
        if (currentRegistrations >= event.getCapacity()) {
            throw new Exception("Event is fully booked.");
        }
        
        Registration registration = new Registration();
        registration.setUser(user);
        registration.setEvent(event);
        registration.setContactEmail(user.getEmail());
        
        return registrationRepository.save(registration);
    }

    public Registration getRegistrationById(Long id) {
        return registrationRepository.findById(id).orElse(null);
    }

    public List<Registration> getUserRegistrations(Long userId) {
        return registrationRepository.findByUserId(userId);
    }
    
    public List<Registration> getEventRegistrations(Long eventId) {
        return registrationRepository.findByEventId(eventId);
    }

    @Transactional
    public void cancelRegistration(Long id) {
        registrationRepository.deleteById(id);
    }
    
    public long getRegistrationCount(Long eventId) {
        return registrationRepository.countByEventId(eventId);
    }
}
