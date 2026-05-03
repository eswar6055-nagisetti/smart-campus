package com.campus.service;

import com.campus.entity.Event;
import com.campus.repository.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class EventService {
    @Autowired
    private EventRepository eventRepository;

    @Cacheable("events")
    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }

    @Cacheable("events")
    public List<Event> getUpcomingEvents() {
        return eventRepository.findByEventDateAfter(LocalDateTime.now());
    }

    public Event getEventById(Long id) {
        return eventRepository.findById(id).orElse(null);
    }

    @Transactional
    @CacheEvict(value = "events", allEntries = true)
    public Event createOrUpdateEvent(Event event) {
        return eventRepository.save(event);
    }

    @Transactional
    @CacheEvict(value = "events", allEntries = true)
    public void deleteEvent(Long id) {
        eventRepository.deleteById(id);
    }

    public List<Event> searchEvents(String department, String type) {
        if (department != null && !department.isEmpty()) {
            return eventRepository.findByDepartmentContainingIgnoreCase(department);
        } else if (type != null && !type.isEmpty()) {
            return eventRepository.findByTypeContainingIgnoreCase(type);
        }
        return getAllEvents();
    }
}
