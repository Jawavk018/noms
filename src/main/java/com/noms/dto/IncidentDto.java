package com.noms.dto;

import com.noms.enums.IncidentSeverity;
import com.noms.enums.IncidentStatus;
import com.noms.enums.IncidentType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;
import java.util.UUID;

public class IncidentDto {
    
    private UUID id;

    @NotNull(message = "Incident type cannot be null")
    private IncidentType incidentType;

    private LocalDateTime reportedAt;

    private UUID boatId;

    @Size(max = 255, message = "Boat name cannot exceed 255 characters")
    private String boatName;

    private Double locationLat;

    private Double locationLng;

    private Integer peopleInvolved;

    @NotNull(message = "Severity cannot be null")
    private IncidentSeverity severity;

    @NotNull(message = "Status cannot be null")
    private IncidentStatus status;

    private UUID operatorId;

    private String operatorName;

    private LocalDateTime resolvedAt;

    @NotBlank(message = "Description cannot be empty")
    private String description;

    // Default constructor
    public IncidentDto() {
    }

    // All arguments constructor
    public IncidentDto(UUID id, IncidentType incidentType, LocalDateTime reportedAt, UUID boatId,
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
        return "IncidentDto{" +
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

        IncidentDto that = (IncidentDto) o;

        if (id != null ? !id.equals(that.id) : that.id != null) return false;
        if (incidentType != that.incidentType) return false;
        if (reportedAt != null ? !reportedAt.equals(that.reportedAt) : that.reportedAt != null) return false;
        if (boatId != null ? !boatId.equals(that.boatId) : that.boatId != null) return false;
        if (boatName != null ? !boatName.equals(that.boatName) : that.boatName != null) return false;
        if (locationLat != null ? !locationLat.equals(that.locationLat) : that.locationLat != null) return false;
        if (locationLng != null ? !locationLng.equals(that.locationLng) : that.locationLng != null) return false;
        if (peopleInvolved != null ? !peopleInvolved.equals(that.peopleInvolved) : that.peopleInvolved != null) return false;
        if (severity != that.severity) return false;
        if (status != that.status) return false;
        if (operatorId != null ? !operatorId.equals(that.operatorId) : that.operatorId != null) return false;
        if (operatorName != null ? !operatorName.equals(that.operatorName) : that.operatorName != null) return false;
        if (resolvedAt != null ? !resolvedAt.equals(that.resolvedAt) : that.resolvedAt != null) return false;
        return description != null ? description.equals(that.description) : that.description == null;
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