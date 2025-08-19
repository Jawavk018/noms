package com.noms.repository;

import com.noms.entity.Incident;
import com.noms.enums.IncidentSeverity;
import com.noms.enums.IncidentStatus;
import com.noms.enums.IncidentType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Repository
public interface IncidentRepository extends JpaRepository<Incident, UUID> {
    List<Incident> findByBoatId(UUID boatId);
    List<Incident> findByStatus(IncidentStatus status);
    List<Incident> findBySeverity(IncidentSeverity severity);
    List<Incident> findByIncidentType(IncidentType incidentType);
    List<Incident> findByReportedAtBetween(LocalDateTime start, LocalDateTime end);
    List<Incident> findByOperatorId(UUID operatorId);
    long countByStatus(IncidentStatus status);
    long countBySeverity(IncidentSeverity severity);
}
