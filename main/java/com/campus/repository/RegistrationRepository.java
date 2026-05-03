package com.campus.repository;

import com.campus.entity.Registration;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface RegistrationRepository extends JpaRepository<Registration, Long> {
    @EntityGraph(attributePaths = {"event", "user"})
    Optional<Registration> findById(Long id);

    @EntityGraph(attributePaths = {"event", "user"})
    List<Registration> findByUserId(Long userId);
    
    @EntityGraph(attributePaths = {"event", "user"})
    List<Registration> findByEventId(Long eventId);
    boolean existsByUserIdAndEventId(Long userId, Long eventId);
    long countByEventId(Long eventId);
}
