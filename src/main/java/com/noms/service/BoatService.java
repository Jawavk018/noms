package com.noms.service;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.noms.dto.BoatDto;
import com.noms.entity.Boat;
import com.noms.enums.BoatStatus;
import com.noms.repository.BoatRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
public class BoatService {

    private final BoatRepository boatRepository;
    private final ModelMapper modelMapper;

    public BoatService(BoatRepository boatRepository, ModelMapper modelMapper) {
        this.boatRepository = boatRepository;
        this.modelMapper = modelMapper;
    }

    // CREATE
    public BoatDto createBoat(BoatDto boatDto) {
        Boat boat = convertToEntity(boatDto);
        boat.setId(null);
        boat.setCreatedAt(LocalDateTime.now());
        boat.setUpdatedAt(LocalDateTime.now());
        boat.setStatus(BoatStatus.ACTIVE);
        Boat saved = boatRepository.save(boat);
        return convertToDto(saved);
    }

    // READ
    public List<BoatDto> getAllBoats() {
        return boatRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public Optional<BoatDto> getBoatById(UUID id) {
        return boatRepository.findById(id).map(this::convertToDto);
    }

    public Optional<BoatDto> getBoatByRegistrationNumber(String registrationNumber) {
        return boatRepository.findByRegistrationNumber(registrationNumber).map(this::convertToDto);
    }

    public List<BoatDto> getBoatsByOwnerId(UUID ownerId) {
        return boatRepository.findByOwnerId(ownerId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public List<BoatDto> getBoatsByNodeId(UUID nodeId) {
        return boatRepository.findByNodeId(nodeId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public List<BoatDto> getBoatsByStatus(BoatStatus status) {
        return boatRepository.findByStatus(status).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public List<BoatDto> getBoatsByType(String boatType) {
        return boatRepository.findByBoatType(boatType).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public List<BoatDto> searchBoatsByName(String name) {
        return boatRepository.findByNameContainingIgnoreCase(name).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public List<BoatDto> getBoatsByManufacturer(String manufacturer) {
        return boatRepository.findByManufacturer(manufacturer).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public List<BoatDto> getBoatsByYearBuilt(Integer yearBuilt) {
        return boatRepository.findByYearBuilt(yearBuilt).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    // UPDATE
    public Optional<BoatDto> updateBoat(UUID id, BoatDto boatDto) {
        return boatRepository.findById(id)
                .map(existing -> {
                    existing.setName(boatDto.getName());
                    existing.setRegistrationNumber(boatDto.getRegistrationNumber());
                    existing.setOwnerId(boatDto.getOwnerId());
                    existing.setNodeId(boatDto.getNodeId());
                    existing.setBoatType(boatDto.getBoatType());
                    existing.setLengthMeters(boatDto.getLengthMeters());
                    existing.setWidthMeters(boatDto.getWidthMeters());
                    existing.setDraftMeters(boatDto.getDraftMeters());
                    existing.setDisplacementTons(boatDto.getDisplacementTons());
                    existing.setYearBuilt(boatDto.getYearBuilt());
                    existing.setManufacturer(boatDto.getManufacturer());
                    existing.setModel(boatDto.getModel());
                    existing.setHullMaterial(boatDto.getHullMaterial());
                    existing.setEngineDetails(boatDto.getEngineDetails());
                    existing.setStatus(boatDto.getStatus());
                    existing.setInsuranceInfo(boatDto.getInsuranceInfo());
                    existing.setSafetyEquipment(boatDto.getSafetyEquipment());
                    existing.setUpdatedAt(LocalDateTime.now());
                    return convertToDto(boatRepository.save(existing));
                });
    }

    public boolean updateBoatStatus(UUID id, BoatStatus status) {
        return boatRepository.findById(id)
                .map(boat -> {
                    boat.setStatus(status);
                    boat.setUpdatedAt(LocalDateTime.now());
                    boatRepository.save(boat);
                    return true;
                }).orElse(false);
    }

    public boolean transferBoatOwnership(UUID boatId, UUID newOwnerId) {
        return boatRepository.findById(boatId)
                .map(boat -> {
                    boat.setOwnerId(newOwnerId);
                    boat.setUpdatedAt(LocalDateTime.now());
                    boatRepository.save(boat);
                    return true;
                }).orElse(false);
    }

    // DELETE
    public void deleteBoat(UUID id) {
        boatRepository.deleteById(id);
    }

    public void deleteBoatsByOwnerId(UUID ownerId) {
        boatRepository.deleteByOwnerId(ownerId);
    }

    // UTILITY
    public boolean existsByRegistrationNumber(String registrationNumber) {
        return boatRepository.existsByRegistrationNumber(registrationNumber);
    }

    public long getTotalBoatCount() {
        return boatRepository.count();
    }

    public long getBoatCountByStatus(BoatStatus status) {
        return boatRepository.countByStatus(status);
    }

    public long getBoatCountByOwnerId(UUID ownerId) {
        return boatRepository.countByOwnerId(ownerId);
    }

    private BoatDto convertToDto(Boat boat) {
        return modelMapper.map(boat, BoatDto.class);
    }

    private Boat convertToEntity(BoatDto boatDto) {
        return modelMapper.map(boatDto, Boat.class);
    }
}
