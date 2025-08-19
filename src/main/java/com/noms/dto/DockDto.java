package com.noms.dto;

import com.noms.enums.DockType;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class DockDto {
    private UUID id;
    private UUID nodeId;
    private String name;
    private String dockNumber;
    private DockType dockType;
    private BigDecimal lengthMeters;
    private BigDecimal widthMeters;
    private BigDecimal maxBoatLength;
    private BigDecimal maxBoatWidth;
    private BigDecimal depthMeters;
    private String utilities;
    private BigDecimal locationLat;
    private BigDecimal locationLng;
    private Boolean isOccupied;
    private Boolean isOperational;
    private BigDecimal dailyRate;
    private BigDecimal monthlyRate;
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
