package com.noms.entity;

import com.noms.enums.BoatStatus;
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
@Table(name = "boats", schema = "nom")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Boat {
    
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;
    
    @Column(nullable = false)
    private String name;
    
    @Column(name = "registration_number", nullable = false, unique = true)
    private String registrationNumber;
    
    @Column(name = "owner_id", nullable = false)
    private UUID ownerId;
    
    @Column(name = "node_id", nullable = false)
    private UUID nodeId;
    
    @Column(name = "boat_type")
    private String boatType;
    
    @Column(name = "length_meters", precision = 5, scale = 2)
    private BigDecimal lengthMeters;
    
    @Column(name = "width_meters", precision = 5, scale = 2)
    private BigDecimal widthMeters;
    
    @Column(name = "draft_meters", precision = 5, scale = 2)
    private BigDecimal draftMeters;
    
    @Column(name = "displacement_tons", precision = 8, scale = 2)
    private BigDecimal displacementTons;
    
    @Column(name = "year_built")
    private Integer yearBuilt;
    
    private String manufacturer;
    
    private String model;
    
    @Column(name = "hull_material")
    private String hullMaterial;
    
    @Column(name = "engine_details", columnDefinition = "jsonb")
    private String engineDetails;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BoatStatus status = BoatStatus.ACTIVE;
    
    @Column(name = "insurance_info", columnDefinition = "jsonb")
    private String insuranceInfo;
    
    @Column(name = "safety_equipment", columnDefinition = "jsonb")
    private String safetyEquipment;
    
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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    public UUID getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(UUID ownerId) {
        this.ownerId = ownerId;
    }

    public UUID getNodeId() {
        return nodeId;
    }

    public void setNodeId(UUID nodeId) {
        this.nodeId = nodeId;
    }

    public String getBoatType() {
        return boatType;
    }

    public void setBoatType(String boatType) {
        this.boatType = boatType;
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

    public BigDecimal getDraftMeters() {
        return draftMeters;
    }

    public void setDraftMeters(BigDecimal draftMeters) {
        this.draftMeters = draftMeters;
    }

    public BigDecimal getDisplacementTons() {
        return displacementTons;
    }

    public void setDisplacementTons(BigDecimal displacementTons) {
        this.displacementTons = displacementTons;
    }

    public Integer getYearBuilt() {
        return yearBuilt;
    }

    public void setYearBuilt(Integer yearBuilt) {
        this.yearBuilt = yearBuilt;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getHullMaterial() {
        return hullMaterial;
    }

    public void setHullMaterial(String hullMaterial) {
        this.hullMaterial = hullMaterial;
    }

    public String getEngineDetails() {
        return engineDetails;
    }

    public void setEngineDetails(String engineDetails) {
        this.engineDetails = engineDetails;
    }

    public BoatStatus getStatus() {
        return status;
    }

    public void setStatus(BoatStatus status) {
        this.status = status;
    }

    public String getInsuranceInfo() {
        return insuranceInfo;
    }

    public void setInsuranceInfo(String insuranceInfo) {
        this.insuranceInfo = insuranceInfo;
    }

    public String getSafetyEquipment() {
        return safetyEquipment;
    }

    public void setSafetyEquipment(String safetyEquipment) {
        this.safetyEquipment = safetyEquipment;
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
