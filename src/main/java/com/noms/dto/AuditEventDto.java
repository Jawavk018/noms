package com.noms.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;
import java.util.UUID;

public class AuditEventDto {
    private UUID id;
    private LocalDateTime timestamp;
    private UUID userId;
    private String username;
    @NotBlank(message = "Event type cannot be empty")
    @Size(max = 100, message = "Event type cannot exceed 100 characters")
    private String eventType;
    @Size(max = 100, message = "Entity type cannot exceed 100 characters")
    private String entityType;
    private UUID entityId;
    private String details;
    @Size(max = 50, message = "IP address cannot exceed 50 characters")
    private String ipAddress;

    // Constructors
    public AuditEventDto() {}

    public AuditEventDto(UUID id, LocalDateTime timestamp, UUID userId, String username, String eventType,
                        String entityType, UUID entityId, String details, String ipAddress) {
        this.id = id;
        this.timestamp = timestamp;
        this.userId = userId;
        this.username = username;
        this.eventType = eventType;
        this.entityType = entityType;
        this.entityId = entityId;
        this.details = details;
        this.ipAddress = ipAddress;
    }

    // Getters and Setters
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }

    public UUID getUserId() { return userId; }
    public void setUserId(UUID userId) { this.userId = userId; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getEventType() { return eventType; }
    public void setEventType(String eventType) { this.eventType = eventType; }

    public String getEntityType() { return entityType; }
    public void setEntityType(String entityType) { this.entityType = entityType; }

    public UUID getEntityId() { return entityId; }
    public void setEntityId(UUID entityId) { this.entityId = entityId; }

    public String getDetails() { return details; }
    public void setDetails(String details) { this.details = details; }

    public String getIpAddress() { return ipAddress; }
    public void setIpAddress(String ipAddress) { this.ipAddress = ipAddress; }
}