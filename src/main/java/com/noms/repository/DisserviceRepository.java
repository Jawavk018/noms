package com.noms.repository;

import com.noms.entity.Disservice;
import com.noms.enums.DisserviceStatus;
import com.noms.enums.DisserviceType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Repository
public interface DisserviceRepository extends JpaRepository<Disservice, UUID> {
    
    // Valid methods that match existing entity fields
    List<Disservice> findByNodeId(UUID nodeId);
    List<Disservice> findByAffectedEntityType(String affectedEntityType);
    List<Disservice> findByAffectedEntityId(UUID affectedEntityId);
    List<Disservice> findByDisserviceType(DisserviceType disserviceType);
    List<Disservice> findByStatus(DisserviceStatus status);
    List<Disservice> findByReportedByUserId(UUID reportedByUserId);
    List<Disservice> findByResolvedByUserId(UUID resolvedByUserId);
    List<Disservice> findByCreatedAtBetween(LocalDateTime start, LocalDateTime end);
    List<Disservice> findByExpectedResolutionAtBeforeAndStatus(LocalDateTime date, DisserviceStatus status);
    List<Disservice> findByAffectedEntityTypeAndAffectedEntityId(String entityType, UUID entityId);
    
    // Delete method
    void deleteByNodeId(UUID nodeId);
    
    // Count methods
    long countByStatus(DisserviceStatus status);
    long countByDisserviceType(DisserviceType disserviceType);
    
    // REMOVED PROBLEMATIC METHODS:
    // - findByBoatId(UUID boatId) - no boatId field
    // - findBySensorId(UUID sensorId) - no sensorId field  
    // - findByReportedBy(UUID reportedBy) - no reportedBy field
    // - findByStartTimeBetween/findByEndTimeBetween - no startTime/endTime fields
}