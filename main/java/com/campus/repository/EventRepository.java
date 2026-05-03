package com.campus.repository;

import com.campus.entity.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
import java.util.List;

public interface EventRepository extends JpaRepository<Event, Long> {
    List<Event> findByEventDateAfter(LocalDateTime date);
    List<Event> findByDepartmentContainingIgnoreCase(String department);
    List<Event> findByTypeContainingIgnoreCase(String type);
}
