package com.noms.repository;

import com.noms.entity.AuditEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Repository
public interface AuditEventRepository extends JpaRepository<AuditEvent, UUID> {
    List<AuditEvent> findByUserId(UUID userId);
    List<AuditEvent> findByEventType(String eventType);
    List<AuditEvent> findByTimestampBetween(LocalDateTime start, LocalDateTime end);
    List<AuditEvent> findByEntityTypeAndEntityId(String entityType, UUID entityId);
}
