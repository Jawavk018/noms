package com.noms.dto;

import com.noms.enums.HlsdDeviceType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;
import java.util.UUID;

public class HlsdDeviceDto {
    private UUID id;
    @NotNull(message = "Node ID cannot be null")
    private UUID nodeId;
    @NotBlank(message = "Device code cannot be empty")
    @Size(max = 50, message = "Device code cannot exceed 50 characters")
    private String deviceCode;
    @NotNull(message = "Device type cannot be null")
    private HlsdDeviceType deviceType;
    @NotBlank(message = "Manufacturer cannot be empty")
    @Size(max = 100, message = "Manufacturer cannot exceed 100 characters")
    private String manufacturer;
    @NotBlank(message = "Model cannot be empty")
    @Size(max = 100, message = "Model cannot exceed 100 characters")
    private String model;
    @NotBlank(message = "Serial number cannot be empty")
    @Size(max = 100, message = "Serial number cannot exceed 100 characters")
    private String serialNumber;
    private String firmwareVersion;
    private LocalDateTime lastCommunication;
    private Integer batteryLevel;
    private Integer signalStrength;
    private Boolean isActive;
    private UUID assignedBoatId;
    private UUID assignedUserId;
    private LocalDateTime calibrationDate;
    private LocalDateTime nextCalibrationDate;
    private String notes;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // Getters and Setters
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public UUID getNodeId() { return nodeId; }
    public void setNodeId(UUID nodeId) { this.nodeId = nodeId; }

    public String getDeviceCode() { return deviceCode; }
    public void setDeviceCode(String deviceCode) { this.deviceCode = deviceCode; }

    public HlsdDeviceType getDeviceType() { return deviceType; }
    public void setDeviceType(HlsdDeviceType deviceType) { this.deviceType = deviceType; }

    public String getManufacturer() { return manufacturer; }
    public void setManufacturer(String manufacturer) { this.manufacturer = manufacturer; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public String getSerialNumber() { return serialNumber; }
    public void setSerialNumber(String serialNumber) { this.serialNumber = serialNumber; }

    public String getFirmwareVersion() { return firmwareVersion; }
    public void setFirmwareVersion(String firmwareVersion) { this.firmwareVersion = firmwareVersion; }

    public LocalDateTime getLastCommunication() { return lastCommunication; }
    public void setLastCommunication(LocalDateTime lastCommunication) { this.lastCommunication = lastCommunication; }

    public Integer getBatteryLevel() { return batteryLevel; }
    public void setBatteryLevel(Integer batteryLevel) { this.batteryLevel = batteryLevel; }

    public Integer getSignalStrength() { return signalStrength; }
    public void setSignalStrength(Integer signalStrength) { this.signalStrength = signalStrength; }

    public Boolean getIsActive() { return isActive; }
    public void setIsActive(Boolean isActive) { this.isActive = isActive; }

    public UUID getAssignedBoatId() { return assignedBoatId; }
    public void setAssignedBoatId(UUID assignedBoatId) { this.assignedBoatId = assignedBoatId; }

    public UUID getAssignedUserId() { return assignedUserId; }
    public void setAssignedUserId(UUID assignedUserId) { this.assignedUserId = assignedUserId; }

    public LocalDateTime getCalibrationDate() { return calibrationDate; }
    public void setCalibrationDate(LocalDateTime calibrationDate) { this.calibrationDate = calibrationDate; }

    public LocalDateTime getNextCalibrationDate() { return nextCalibrationDate; }
    public void setNextCalibrationDate(LocalDateTime nextCalibrationDate) { this.nextCalibrationDate = nextCalibrationDate; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}