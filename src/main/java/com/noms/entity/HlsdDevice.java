package com.noms.entity;

import com.noms.enums.HlsdDeviceType;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "hlsd_devices", schema = "athun")
public class HlsdDevice {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @Column(name = "node_id", nullable = false)
    private UUID nodeId;

    @Column(name = "device_code", nullable = false, unique = true)
    private String deviceCode;

    @Enumerated(EnumType.STRING)
    @Column(name = "device_type", nullable = false)
    private HlsdDeviceType deviceType;

    @Column(nullable = false)
    private String manufacturer;

    @Column(nullable = false)
    private String model;

    @Column(name = "serial_number", nullable = false, unique = true)
    private String serialNumber;

    @Column(name = "firmware_version")
    private String firmwareVersion;

    @Column(name = "last_communication")
    private LocalDateTime lastCommunication;

    @Column(name = "battery_level")
    private Integer batteryLevel;

    @Column(name = "signal_strength")
    private Integer signalStrength;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive = true;

    @Column(name = "assigned_boat_id")
    private UUID assignedBoatId;

    @Column(name = "assigned_user_id")
    private UUID assignedUserId;

    @Column(name = "calibration_date")
    private LocalDateTime calibrationDate;

    @Column(name = "next_calibration_date")
    private LocalDateTime nextCalibrationDate;

    @Column(columnDefinition = "TEXT")
    private String notes;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    // Constructors
    public HlsdDevice() {}

    public HlsdDevice(UUID id, UUID nodeId, String deviceCode, HlsdDeviceType deviceType, String manufacturer,
                     String model, String serialNumber, String firmwareVersion, LocalDateTime lastCommunication,
                     Integer batteryLevel, Integer signalStrength, Boolean isActive, UUID assignedBoatId,
                     UUID assignedUserId, LocalDateTime calibrationDate, LocalDateTime nextCalibrationDate,
                     String notes, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.nodeId = nodeId;
        this.deviceCode = deviceCode;
        this.deviceType = deviceType;
        this.manufacturer = manufacturer;
        this.model = model;
        this.serialNumber = serialNumber;
        this.firmwareVersion = firmwareVersion;
        this.lastCommunication = lastCommunication;
        this.batteryLevel = batteryLevel;
        this.signalStrength = signalStrength;
        this.isActive = isActive;
        this.assignedBoatId = assignedBoatId;
        this.assignedUserId = assignedUserId;
        this.calibrationDate = calibrationDate;
        this.nextCalibrationDate = nextCalibrationDate;
        this.notes = notes;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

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