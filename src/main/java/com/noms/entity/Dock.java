package com.noms.entity;

import com.noms.enums.DockType;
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
@Table(name = "docks", schema = "masters")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Dock {
    
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;
    
    @Column(name = "node_id", nullable = false)
    private UUID nodeId;
    
    @Column(nullable = false)
    private String name;
    
    @Column(name = "dock_number", nullable = false)
    private String dockNumber;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "dock_type", nullable = false)
    private DockType dockType;
    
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
    
    @Column(columnDefinition = "jsonb")
    private String utilities;
    
    @Column(name = "location_lat", precision = 10, scale = 8)
    private BigDecimal locationLat;
    
    @Column(name = "location_lng", precision = 11, scale = 8)
    private BigDecimal locationLng;
    
    @Column(name = "is_occupied", nullable = false)
    private Boolean isOccupied = false;
    
    @Column(name = "is_operational", nullable = false)
    private Boolean isOperational = true;
    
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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDockNumber() {
        return dockNumber;
    }

    public void setDockNumber(String dockNumber) {
        this.dockNumber = dockNumber;
    }

    public DockType getDockType() {
        return dockType;
    }

    public void setDockType(DockType dockType) {
        this.dockType = dockType;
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

    public String getUtilities() {
        return utilities;
    }

    public void setUtilities(String utilities) {
        this.utilities = utilities;
    }

    public BigDecimal getLocationLat() {
        return locationLat;
    }

    public void setLocationLat(BigDecimal locationLat) {
        this.locationLat = locationLat;
    }

    public BigDecimal getLocationLng() {
        return locationLng;
    }

    public void setLocationLng(BigDecimal locationLng) {
        this.locationLng = locationLng;
    }

    public Boolean getIsOccupied() {
        return isOccupied;
    }

    public void setIsOccupied(Boolean isOccupied) {
        this.isOccupied = isOccupied;
    }

    public Boolean getIsOperational() {
        return isOperational;
    }

    public void setIsOperational(Boolean isOperational) {
        this.isOperational = isOperational;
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
