package com.noms.dto;

import com.noms.enums.BulletinPriority;
import com.noms.enums.BulletinStatus;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

public class BulletinDto {
    private UUID id;
    @NotNull(message = "Node ID cannot be null")
    private UUID nodeId;
    @NotBlank(message = "Title cannot be empty")
    @Size(max = 255, message = "Title cannot exceed 255 characters")
    private String title;
    @NotBlank(message = "Content cannot be empty")
    private String content;
    @NotNull(message = "Priority cannot be null")
    private BulletinPriority priority;
    @NotNull(message = "Status cannot be null")
    private BulletinStatus status;
    @NotNull(message = "Start date cannot be null")
    private LocalDate startDate;
    @FutureOrPresent(message = "End date must be in the present or future")
    private LocalDate endDate;
    private UUID createdBy;
    private String reportedBy;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // Constructors
    public BulletinDto() {}

    public BulletinDto(UUID id, UUID nodeId, String title, String content, BulletinPriority priority,
                      BulletinStatus status, LocalDate startDate, LocalDate endDate, UUID createdBy,
                      String reportedBy, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.nodeId = nodeId;
        this.title = title;
        this.content = content;
        this.priority = priority;
        this.status = status;
        this.startDate = startDate;
        this.endDate = endDate;
        this.createdBy = createdBy;
        this.reportedBy = reportedBy;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    // Getters and Setters
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public UUID getNodeId() { return nodeId; }
    public void setNodeId(UUID nodeId) { this.nodeId = nodeId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public BulletinPriority getPriority() { return priority; }
    public void setPriority(BulletinPriority priority) { this.priority = priority; }

    public BulletinStatus getStatus() { return status; }
    public void setStatus(BulletinStatus status) { this.status = status; }

    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }

    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }

    public UUID getCreatedBy() { return createdBy; }
    public void setCreatedBy(UUID createdBy) { this.createdBy = createdBy; }

    public String getReportedBy() { return reportedBy; }
    public void setReportedBy(String reportedBy) { this.reportedBy = reportedBy; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}