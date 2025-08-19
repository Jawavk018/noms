package com.noms.repository;

import com.noms.entity.Alert;
import com.noms.enums.AlertSeverity;
import com.noms.enums.AlertStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Repository
public interface AlertRepository extends JpaRepository<Alert, UUID> {
    
    // Basic JPA methods are inherited from JpaRepository:
    // - findAll()
    // - findById(UUID id)
    // - save(Alert entity)
    // - saveAll(Iterable<Alert> entities)
    // - deleteById(UUID id)
    // - delete(Alert entity)
    // - deleteAll(Iterable<Alert> entities)
    // - deleteAllById(Iterable<UUID> ids)
    // - count()
    // - existsById(UUID id)
    
    // Custom query methods
    List<Alert> findByNodeId(UUID nodeId);
    List<Alert> findByBoatId(UUID boatId);
    List<Alert> findByStatus(AlertStatus status);
    List<Alert> findBySeverity(AlertSeverity severity);
    List<Alert> findByAlertType(String alertType);
    List<Alert> findByTriggeredAtBetween(LocalDateTime startDate, LocalDateTime endDate);
    List<Alert> findByStatusAndSeverity(AlertStatus status, AlertSeverity severity);
    void deleteByStatus(AlertStatus status);
    long countByStatus(AlertStatus status);
    long countBySeverity(AlertSeverity severity);
    long countByNodeId(UUID nodeId);
}
