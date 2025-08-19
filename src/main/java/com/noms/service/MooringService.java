package com.noms.service;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.noms.dto.MooringDto;
import com.noms.entity.Mooring;
import com.noms.enums.MooringType;
import com.noms.repository.MooringRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
public class MooringService {

    private final MooringRepository mooringRepository;
    private final ModelMapper modelMapper;

    public MooringService(MooringRepository mooringRepository, ModelMapper modelMapper) {
        this.mooringRepository = mooringRepository;
        this.modelMapper = modelMapper;
    }

    // CREATE
    public MooringDto createMooring(MooringDto mooringDto) {
        Mooring mooring = modelMapper.map(mooringDto, Mooring.class);
        mooring.setId(null); // Ensure new entity
        mooring.setCreatedAt(LocalDateTime.now());
        mooring.setUpdatedAt(LocalDateTime.now());
        mooring.setIsAvailable(true); // Default status
        Mooring saved = mooringRepository.save(mooring);
        return modelMapper.map(saved, MooringDto.class);
    }

    // READ
    public List<MooringDto> getAllMoorings() {
        return mooringRepository.findAll().stream()
                .map(mooring -> modelMapper.map(mooring, MooringDto.class))
                .collect(Collectors.toList());
    }

    public Optional<MooringDto> getMooringById(UUID id) { // Changed ID type to UUID
        return mooringRepository.findById(id).map(mooring -> modelMapper.map(mooring, MooringDto.class));
    }

    public List<MooringDto> getMooringsByNodeId(UUID nodeId) {
        return mooringRepository.findByNodeId(nodeId).stream()
                .map(mooring -> modelMapper.map(mooring, MooringDto.class))
                .collect(Collectors.toList());
    }

    public List<MooringDto> getMooringsByType(MooringType mooringType) {
        return mooringRepository.findByMooringType(mooringType).stream()
                .map(mooring -> modelMapper.map(mooring, MooringDto.class))
                .collect(Collectors.toList());
    }

    public List<MooringDto> getAvailableMoorings() {
        return mooringRepository.findByIsAvailableTrue().stream()
                .map(mooring -> modelMapper.map(mooring, MooringDto.class))
                .collect(Collectors.toList());
    }

    public List<MooringDto> getMooringsByBoatId(UUID boatId) { // Changed ID type to UUID
        return mooringRepository.findByAssignedBoatId(boatId).stream()
                .map(mooring -> modelMapper.map(mooring, MooringDto.class))
                .collect(Collectors.toList());
    }

    public Optional<MooringDto> getMooringByCode(String mooringCode) {
        return mooringRepository.findByMooringCode(mooringCode).map(mooring -> modelMapper.map(mooring, MooringDto.class));
    }

    // UPDATE
    public Optional<MooringDto> updateMooring(UUID id, MooringDto mooringDto) { // Changed ID type to UUID
        return mooringRepository.findById(id)
                .map(existing -> {
                    existing.setNodeId(mooringDto.getNodeId());
                    existing.setMooringCode(mooringDto.getMooringCode());
                    existing.setMooringType(mooringDto.getMooringType());
                    existing.setLatitude(mooringDto.getLatitude());
                    existing.setLongitude(mooringDto.getLongitude());
                    existing.setIsAvailable(mooringDto.getIsAvailable());
                    existing.setAssignedBoatId(mooringDto.getAssignedBoatId());
                    existing.setLastInspectedAt(mooringDto.getLastInspectedAt());
                    existing.setNextInspectionDue(mooringDto.getNextInspectionDue());
                    existing.setNotes(mooringDto.getNotes());
                    existing.setUpdatedAt(LocalDateTime.now());
                    return modelMapper.map(mooringRepository.save(existing), MooringDto.class);
                });
    }

    public Optional<MooringDto> assignBoatToMooring(UUID mooringId, UUID boatId) { // Changed ID type to UUID
        return mooringRepository.findById(mooringId)
                .map(mooring -> {
                    mooring.setAssignedBoatId(boatId);
                    mooring.setIsAvailable(false);
                    mooring.setUpdatedAt(LocalDateTime.now());
                    return modelMapper.map(mooringRepository.save(mooring), MooringDto.class);
                });
    }

    public Optional<MooringDto> unassignBoatFromMooring(UUID mooringId) { // Changed ID type to UUID
        return mooringRepository.findById(mooringId)
                .map(mooring -> {
                    mooring.setAssignedBoatId(null);
                    mooring.setIsAvailable(true);
                    mooring.setUpdatedAt(LocalDateTime.now());
                    return modelMapper.map(mooringRepository.save(mooring), MooringDto.class);
                });
    }

    // DELETE
    public boolean deleteMooring(UUID id) { // Changed ID type to UUID
        if (mooringRepository.existsById(id)) {
            mooringRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public void deleteMooringsByNodeId(UUID nodeId) {
        mooringRepository.deleteByNodeId(nodeId);
    }

    // UTILITY
    public long getTotalMooringCount() {
        return mooringRepository.count();
    }

    public long getAvailableMooringCount() {
        return mooringRepository.countByIsAvailableTrue();
    }

    public long getMooringCountByType(MooringType type) {
        return mooringRepository.countByMooringType(type);
    }

    public List<MooringDto> getMooringsNeedingInspection() {
        return mooringRepository.findByNextInspectionDueBefore(LocalDateTime.now()).stream()
                .map(mooring -> modelMapper.map(mooring, MooringDto.class))
                .collect(Collectors.toList());
    }
}
