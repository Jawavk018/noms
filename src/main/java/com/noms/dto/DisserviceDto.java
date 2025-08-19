package com.noms.dto;

import com.noms.enums.DisserviceStatus;
import com.noms.enums.DisserviceType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;
import java.util.UUID;

public class DisserviceDto {
    private UUID id;
    @NotNull(message = "Node ID cannot be null")
    private UUID nodeId;
    @NotBlank(message = "Affected entity type cannot be empty")
    @Size(max = 100, message = "Affected entity type cannot exceed 100 characters")
    private String affectedEntityType;
    private UUID affectedEntityId;
    @NotNull(message = "Disservice type cannot be null")
    private DisserviceType disserviceType;
    @NotBlank(message = "Title cannot be empty")
    @Size(max = 255, message = "Title cannot exceed 255 characters")
    private String title;
    @NotBlank(message = "Description cannot be empty")
    private String description;
    @NotNull(message = "Status cannot be null")
    private DisserviceStatus status;
    private UUID reportedByUserId;
    private String reportedByUsername;
    private UUID resolvedByUserId;
    private String resolvedByUsername;
    private LocalDateTime resolvedAt;
    private LocalDateTime expectedResolutionAt;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // Constructors
    public DisserviceDto() {}

    public DisserviceDto(UUID id, UUID nodeId, String affectedEntityType, UUID affectedEntityId,
                        DisserviceType disserviceType, String title, String description, DisserviceStatus status,
                        UUID reportedByUserId, String reportedByUsername, UUID resolvedByUserId,
                        String resolvedByUsername, LocalDateTime resolvedAt, LocalDateTime expectedResolutionAt,
                        LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.nodeId = nodeId;
        this.affectedEntityType = affectedEntityType;
        this.affectedEntityId = affectedEntityId;
        this.disserviceType = disserviceType;
        this.title = title;
        this.description = description;
        this.status = status;
        this.reportedByUserId = reportedByUserId;
        this.reportedByUsername = reportedByUsername;
        this.resolvedByUserId = resolvedByUserId;
        this.resolvedByUsername = resolvedByUsername;
        this.resolvedAt = resolvedAt;
        this.expectedResolutionAt = expectedResolutionAt;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    // Getters and Setters
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public UUID getNodeId() { return nodeId; }
    public void setNodeId(UUID nodeId) { this.nodeId = nodeId; }

    public String getAffectedEntityType() { return affectedEntityType; }
    public void setAffectedEntityType(String affectedEntityType) { this.affectedEntityType = affectedEntityType; }

    public UUID getAffectedEntityId() { return affectedEntityId; }
    public void setAffectedEntityId(UUID affectedEntityId) { this.affectedEntityId = affectedEntityId; }

    public DisserviceType getDisserviceType() { return disserviceType; }
    public void setDisserviceType(DisserviceType disserviceType) { this.disserviceType = disserviceType; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public DisserviceStatus getStatus() { return status; }
    public void setStatus(DisserviceStatus status) { this.status = status; }

    public UUID getReportedByUserId() { return reportedByUserId; }
    public void setReportedByUserId(UUID reportedByUserId) { this.reportedByUserId = reportedByUserId; }

    public String getReportedByUsername() { return reportedByUsername; }
    public void setReportedByUsername(String reportedByUsername) { this.reportedByUsername = reportedByUsername; }

    public UUID getResolvedByUserId() { return resolvedByUserId; }
    public void setResolvedByUserId(UUID resolvedByUserId) { this.resolvedByUserId = resolvedByUserId; }

    public String getResolvedByUsername() { return resolvedByUsername; }
    public void setResolvedByUsername(String resolvedByUsername) { this.resolvedByUsername = resolvedByUsername; }

    public LocalDateTime getResolvedAt() { return resolvedAt; }
    public void setResolvedAt(LocalDateTime resolvedAt) { this.resolvedAt = resolvedAt; }

    public LocalDateTime getExpectedResolutionAt() { return expectedResolutionAt; }
    public void setExpectedResolutionAt(LocalDateTime expectedResolutionAt) { this.expectedResolutionAt = expectedResolutionAt; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}