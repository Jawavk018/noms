package com.noms.entity;

import com.noms.enums.IncidentSeverity;
import com.noms.enums.IncidentStatus;
import com.noms.enums.IncidentType;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "incidents", schema = "athun")
public class Incident {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @Column(name = "incident_type", nullable = false)
    @Enumerated(EnumType.STRING)
    private IncidentType incidentType;

    @Column(name = "reported_at", nullable = false, updatable = false)
    @CreationTimestamp
    private LocalDateTime reportedAt;

    @Column(name = "boat_id")
    private UUID boatId;

    @Column(name = "boat_name")
    private String boatName;

    @Column(name = "location_lat")
    private Double locationLat;

    @Column(name = "location_lng")
    private Double locationLng;

    @Column(name = "people_involved")
    private Integer peopleInvolved;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private IncidentSeverity severity;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private IncidentStatus status;

    @Column(name = "operator_id")
    private UUID operatorId;

    @Column(name = "operator_name")
    private String operatorName;

    @Column(name = "resolved_at")
    private LocalDateTime resolvedAt;

    @Column(columnDefinition = "TEXT")
    private String description;

    // Default constructor
    public Incident() {
    }

    // All arguments constructor
    public Incident(UUID id, IncidentType incidentType, LocalDateTime reportedAt, UUID boatId,
                   String boatName, Double locationLat, Double locationLng, Integer peopleInvolved,
                   IncidentSeverity severity, IncidentStatus status, UUID operatorId, String operatorName,
                   LocalDateTime resolvedAt, String description) {
        this.id = id;
        this.incidentType = incidentType;
        this.reportedAt = reportedAt;
        this.boatId = boatId;
        this.boatName = boatName;
        this.locationLat = locationLat;
        this.locationLng = locationLng;
        this.peopleInvolved = peopleInvolved;
        this.severity = severity;
        this.status = status;
        this.operatorId = operatorId;
        this.operatorName = operatorName;
        this.resolvedAt = resolvedAt;
        this.description = description;
    }

    // Getters
    public UUID getId() {
        return id;
    }

    public IncidentType getIncidentType() {
        return incidentType;
    }

    public LocalDateTime getReportedAt() {
        return reportedAt;
    }

    public UUID getBoatId() {
        return boatId;
    }

    public String getBoatName() {
        return boatName;
    }

    public Double getLocationLat() {
        return locationLat;
    }

    public Double getLocationLng() {
        return locationLng;
    }

    public Integer getPeopleInvolved() {
        return peopleInvolved;
    }

    public IncidentSeverity getSeverity() {
        return severity;
    }

    public IncidentStatus getStatus() {
        return status;
    }

    public UUID getOperatorId() {
        return operatorId;
    }

    public String getOperatorName() {
        return operatorName;
    }

    public LocalDateTime getResolvedAt() {
        return resolvedAt;
    }

    public String getDescription() {
        return description;
    }

    // Setters
    public void setId(UUID id) {
        this.id = id;
    }

    public void setIncidentType(IncidentType incidentType) {
        this.incidentType = incidentType;
    }

    public void setReportedAt(LocalDateTime reportedAt) {
        this.reportedAt = reportedAt;
    }

    public void setBoatId(UUID boatId) {
        this.boatId = boatId;
    }

    public void setBoatName(String boatName) {
        this.boatName = boatName;
    }

    public void setLocationLat(Double locationLat) {
        this.locationLat = locationLat;
    }

    public void setLocationLng(Double locationLng) {
        this.locationLng = locationLng;
    }

    public void setPeopleInvolved(Integer peopleInvolved) {
        this.peopleInvolved = peopleInvolved;
    }

    public void setSeverity(IncidentSeverity severity) {
        this.severity = severity;
    }

    public void setStatus(IncidentStatus status) {
        this.status = status;
    }

    public void setOperatorId(UUID operatorId) {
        this.operatorId = operatorId;
    }

    public void setOperatorName(String operatorName) {
        this.operatorName = operatorName;
    }

    public void setResolvedAt(LocalDateTime resolvedAt) {
        this.resolvedAt = resolvedAt;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    // toString method for debugging
    @Override
    public String toString() {
        return "Incident{" +
                "id=" + id +
                ", incidentType=" + incidentType +
                ", reportedAt=" + reportedAt +
                ", boatId=" + boatId +
                ", boatName='" + boatName + '\'' +
                ", locationLat=" + locationLat +
                ", locationLng=" + locationLng +
                ", peopleInvolved=" + peopleInvolved +
                ", severity=" + severity +
                ", status=" + status +
                ", operatorId=" + operatorId +
                ", operatorName='" + operatorName + '\'' +
                ", resolvedAt=" + resolvedAt +
                ", description='" + description + '\'' +
                '}';
    }

    // equals and hashCode methods
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Incident incident = (Incident) o;

        if (id != null ? !id.equals(incident.id) : incident.id != null) return false;
        if (incidentType != incident.incidentType) return false;
        if (reportedAt != null ? !reportedAt.equals(incident.reportedAt) : incident.reportedAt != null) return false;
        if (boatId != null ? !boatId.equals(incident.boatId) : incident.boatId != null) return false;
        if (boatName != null ? !boatName.equals(incident.boatName) : incident.boatName != null) return false;
        if (locationLat != null ? !locationLat.equals(incident.locationLat) : incident.locationLat != null) return false;
        if (locationLng != null ? !locationLng.equals(incident.locationLng) : incident.locationLng != null) return false;
        if (peopleInvolved != null ? !peopleInvolved.equals(incident.peopleInvolved) : incident.peopleInvolved != null) return false;
        if (severity != incident.severity) return false;
        if (status != incident.status) return false;
        if (operatorId != null ? !operatorId.equals(incident.operatorId) : incident.operatorId != null) return false;
        if (operatorName != null ? !operatorName.equals(incident.operatorName) : incident.operatorName != null) return false;
        if (resolvedAt != null ? !resolvedAt.equals(incident.resolvedAt) : incident.resolvedAt != null) return false;
        return description != null ? description.equals(incident.description) : incident.description == null;
    }

    @Override
    public int hashCode() {
        int result = id != null ? id.hashCode() : 0;
        result = 31 * result + (incidentType != null ? incidentType.hashCode() : 0);
        result = 31 * result + (reportedAt != null ? reportedAt.hashCode() : 0);
        result = 31 * result + (boatId != null ? boatId.hashCode() : 0);
        result = 31 * result + (boatName != null ? boatName.hashCode() : 0);
        result = 31 * result + (locationLat != null ? locationLat.hashCode() : 0);
        result = 31 * result + (locationLng != null ? locationLng.hashCode() : 0);
        result = 31 * result + (peopleInvolved != null ? peopleInvolved.hashCode() : 0);
        result = 31 * result + (severity != null ? severity.hashCode() : 0);
        result = 31 * result + (status != null ? status.hashCode() : 0);
        result = 31 * result + (operatorId != null ? operatorId.hashCode() : 0);
        result = 31 * result + (operatorName != null ? operatorName.hashCode() : 0);
        result = 31 * result + (resolvedAt != null ? resolvedAt.hashCode() : 0);
        result = 31 * result + (description != null ? description.hashCode() : 0);
        return result;
    }
}