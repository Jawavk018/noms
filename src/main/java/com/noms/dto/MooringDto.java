package com.noms.dto;

import com.noms.enums.MooringType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class MooringDto {
    private UUID id; // Changed from Long to UUID

    @NotNull(message = "Node ID cannot be null")
    private UUID nodeId;

    @NotBlank(message = "Mooring code cannot be empty")
    @Size(max = 50, message = "Mooring code cannot exceed 50 characters")
    private String mooringCode;

    @NotNull(message = "Mooring type cannot be null")
    private MooringType mooringType;

    @NotNull(message = "Latitude cannot be null")
    private Double latitude;

    @NotNull(message = "Longitude cannot be null")
    private Double longitude;

    private Boolean isAvailable;

    private UUID assignedBoatId; // Changed from Long to UUID

    private LocalDateTime lastInspectedAt;

    private LocalDateTime nextInspectionDue;

    private String notes;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    // Getters and Setters
    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public UUID getNodeId() {
        return nodeId;
    }

    public void setNodeId(UUID nodeId) {
        this.nodeId = nodeId;
    }

    public String getMooringCode() {
        return mooringCode;
    }

    public void setMooringCode(String mooringCode) {
        this.mooringCode = mooringCode;
    }

    public MooringType getMooringType() {
        return mooringType;
    }

    public void setMooringType(MooringType mooringType) {
        this.mooringType = mooringType;
    }

    public Double getLatitude() {
        return latitude;
    }

    public void setLatitude(Double latitude) {
        this.latitude = latitude;
    }

    public Double getLongitude() {
        return longitude;
    }

    public void setLongitude(Double longitude) {
        this.longitude = longitude;
    }

    public Boolean getIsAvailable() {
        return isAvailable;
    }

    public void setIsAvailable(Boolean isAvailable) {
        this.isAvailable = isAvailable;
    }

    public UUID getAssignedBoatId() {
        return assignedBoatId;
    }

    public void setAssignedBoatId(UUID assignedBoatId) {
        this.assignedBoatId = assignedBoatId;
    }

    public LocalDateTime getLastInspectedAt() {
        return lastInspectedAt;
    }

    public void setLastInspectedAt(LocalDateTime lastInspectedAt) {
        this.lastInspectedAt = lastInspectedAt;
    }

    public LocalDateTime getNextInspectionDue() {
        return nextInspectionDue;
    }

    public void setNextInspectionDue(LocalDateTime nextInspectionDue) {
        this.nextInspectionDue = nextInspectionDue;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
