package com.noms.entity;

import com.noms.enums.DisserviceStatus;
import com.noms.enums.DisserviceType;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "disservices", schema = "athun")
public class Disservice {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @Column(name = "node_id", nullable = false)
    private UUID nodeId;
    
    @Column(name = "boat_id")
    private UUID boatId;

    @Column(name = "affected_entity_type", nullable = false)
    private String affectedEntityType;

    @Column(name = "affected_entity_id")
    private UUID affectedEntityId;

    @Enumerated(EnumType.STRING)
    @Column(name = "disservice_type", nullable = false)
    private DisserviceType disserviceType;

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DisserviceStatus status;

    @Column(name = "reported_by_user_id")
    private UUID reportedByUserId;

    @Column(name = "reported_by_username")
    private String reportedByUsername;

    @Column(name = "resolved_by_user_id")
    private UUID resolvedByUserId;

    @Column(name = "resolved_by_username")
    private String resolvedByUsername;

    @Column(name = "resolved_at")
    private LocalDateTime resolvedAt;

    @Column(name = "expected_resolution_at")
    private LocalDateTime expectedResolutionAt;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    // Constructors
    public Disservice() {}

    public Disservice(UUID id, UUID nodeId, String affectedEntityType, UUID affectedEntityId,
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
    
    public UUID getBoatId() { return boatId; }
    public void setBoatId(UUID boatId) { this.boatId = boatId; }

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