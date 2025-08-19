package com.noms.entity;

import com.noms.enums.MooringType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "moorings", schema = "athun")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Mooring {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id; // Changed from Long to UUID

    @Column(name = "node_id", nullable = false)
    private UUID nodeId;

    @Column(name = "mooring_code", nullable = false, unique = true)
    private String mooringCode;

    @Enumerated(EnumType.STRING)
    @Column(name = "mooring_type", nullable = false)
    private MooringType mooringType;

    @Column(nullable = false)
    private Double latitude;

    @Column(nullable = false)
    private Double longitude;

    @Column(name = "is_available", nullable = false)
    private Boolean isAvailable = true;

    @Column(name = "assigned_boat_id")
    private UUID assignedBoatId; // Changed from Long to UUID

    @Column(name = "last_inspected_at")
    private LocalDateTime lastInspectedAt;

    @Column(name = "next_inspection_due")
    private LocalDateTime nextInspectionDue;

    @Column(columnDefinition = "TEXT")
    private String notes;

    @Column(name = "length_meters", precision = 5, scale = 2)
    private BigDecimal lengthMeters;

    @Column(name = "width_meters", precision = 5, scale = 2)
    private BigDecimal widthMeters;

    @Column(name = "max_boat_length", precision = 5, scale = 2)
    private BigDecimal maxBoatLength;

    @Column(name = "max_boat_width", precision = 5, scale = 2)
    private BigDecimal maxBoatWidth;

    @Column(name = "depth_meters", precision = 5, scale = 2)
    private BigDecimal depthMeters;

    @Column(name = "daily_rate", precision = 10, scale = 2)
    private BigDecimal dailyRate;

    @Column(name = "monthly_rate", precision = 10, scale = 2)
    private BigDecimal monthlyRate;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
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

    public BigDecimal getLengthMeters() {
        return lengthMeters;
    }

    public void setLengthMeters(BigDecimal lengthMeters) {
        this.lengthMeters = lengthMeters;
    }

    public BigDecimal getWidthMeters() {
        return widthMeters;
    }

    public void setWidthMeters(BigDecimal widthMeters) {
        this.widthMeters = widthMeters;
    }

    public BigDecimal getMaxBoatLength() {
        return maxBoatLength;
    }

    public void setMaxBoatLength(BigDecimal maxBoatLength) {
        this.maxBoatLength = maxBoatLength;
    }

    public BigDecimal getMaxBoatWidth() {
        return maxBoatWidth;
    }

    public void setMaxBoatWidth(BigDecimal maxBoatWidth) {
        this.maxBoatWidth = maxBoatWidth;
    }

    public BigDecimal getDepthMeters() {
        return depthMeters;
    }

    public void setDepthMeters(BigDecimal depthMeters) {
        this.depthMeters = depthMeters;
    }

    public BigDecimal getDailyRate() {
        return dailyRate;
    }

    public void setDailyRate(BigDecimal dailyRate) {
        this.dailyRate = dailyRate;
    }

    public BigDecimal getMonthlyRate() {
        return monthlyRate;
    }

    public void setMonthlyRate(BigDecimal monthlyRate) {
        this.monthlyRate = monthlyRate;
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
