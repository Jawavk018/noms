package com.noms.service;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.noms.dto.DisserviceDto;
import com.noms.entity.Disservice;
import com.noms.enums.DisserviceStatus;
import com.noms.enums.DisserviceType;
import com.noms.repository.DisserviceRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
public class DisserviceService {

    private final DisserviceRepository disserviceRepository;
    private final ModelMapper modelMapper;

    public DisserviceService(DisserviceRepository disserviceRepository, ModelMapper modelMapper) {
        this.disserviceRepository = disserviceRepository;
        this.modelMapper = modelMapper;
    }

    // CREATE
    public DisserviceDto createDisservice(DisserviceDto disserviceDto) {
        Disservice disservice = modelMapper.map(disserviceDto, Disservice.class);
        disservice.setId(null); // Ensure new entity
        disservice.setCreatedAt(LocalDateTime.now());
        disservice.setUpdatedAt(LocalDateTime.now());
        disservice.setStatus(DisserviceStatus.ACTIVE); // Default status
        Disservice saved = disserviceRepository.save(disservice);
        return modelMapper.map(saved, DisserviceDto.class);
    }

    // READ
    public List<DisserviceDto> getAllDisservices() {
        return disserviceRepository.findAll().stream()
                .map(disservice -> modelMapper.map(disservice, DisserviceDto.class))
                .collect(Collectors.toList());
    }

    public Optional<DisserviceDto> getDisserviceById(UUID id) { // Changed ID type to UUID
        return disserviceRepository.findById(id).map(disservice -> modelMapper.map(disservice, DisserviceDto.class));
    }

    public List<DisserviceDto> getDisservicesByNodeId(UUID nodeId) {
        return disserviceRepository.findByNodeId(nodeId).stream()
                .map(disservice -> modelMapper.map(disservice, DisserviceDto.class))
                .collect(Collectors.toList());
    }

    public List<DisserviceDto> getDisservicesByStatus(DisserviceStatus status) {
        return disserviceRepository.findByStatus(status).stream()
                .map(disservice -> modelMapper.map(disservice, DisserviceDto.class))
                .collect(Collectors.toList());
    }

    public List<DisserviceDto> getDisservicesByType(DisserviceType type) {
        return disserviceRepository.findByDisserviceType(type).stream()
                .map(disservice -> modelMapper.map(disservice, DisserviceDto.class))
                .collect(Collectors.toList());
    }

    public List<DisserviceDto> getActiveDisservices() {
        return disserviceRepository.findByStatus(DisserviceStatus.ACTIVE).stream()
                .map(disservice -> modelMapper.map(disservice, DisserviceDto.class))
                .collect(Collectors.toList());
    }

    public List<DisserviceDto> getDisservicesByAffectedEntity(String entityType, UUID entityId) {
        return disserviceRepository.findByAffectedEntityTypeAndAffectedEntityId(entityType, entityId).stream()
                .map(disservice -> modelMapper.map(disservice, DisserviceDto.class))
                .collect(Collectors.toList());
    }

    // UPDATE
    public Optional<DisserviceDto> updateDisservice(UUID id, DisserviceDto disserviceDto) { // Changed ID type to UUID
        return disserviceRepository.findById(id)
                .map(existing -> {
                    existing.setNodeId(disserviceDto.getNodeId());
                    existing.setAffectedEntityType(disserviceDto.getAffectedEntityType());
                    existing.setAffectedEntityId(disserviceDto.getAffectedEntityId());
                    existing.setDisserviceType(disserviceDto.getDisserviceType());
                    existing.setTitle(disserviceDto.getTitle());
                    existing.setDescription(disserviceDto.getDescription());
                    existing.setStatus(disserviceDto.getStatus());
                    existing.setReportedByUserId(disserviceDto.getReportedByUserId());
                    existing.setReportedByUsername(disserviceDto.getReportedByUsername());
                    existing.setResolvedByUserId(disserviceDto.getResolvedByUserId());
                    existing.setResolvedByUsername(disserviceDto.getResolvedByUsername());
                    existing.setResolvedAt(disserviceDto.getResolvedAt());
                    existing.setExpectedResolutionAt(disserviceDto.getExpectedResolutionAt());
                    existing.setUpdatedAt(LocalDateTime.now());
                    return modelMapper.map(disserviceRepository.save(existing), DisserviceDto.class);
                });
    }

    public Optional<DisserviceDto> updateDisserviceStatus(UUID id, DisserviceStatus status) { // Changed ID type to UUID
        return disserviceRepository.findById(id)
                .map(disservice -> {
                    disservice.setStatus(status);
                    if (status == DisserviceStatus.RESOLVED) {
                        disservice.setResolvedAt(LocalDateTime.now());
                    } else if (disservice.getResolvedAt() != null && status != DisserviceStatus.RESOLVED) {
                        disservice.setResolvedAt(null); // Clear resolved time if status changes from resolved
                    }
                    disservice.setUpdatedAt(LocalDateTime.now());
                    return modelMapper.map(disserviceRepository.save(disservice), DisserviceDto.class);
                });
    }

    public Optional<DisserviceDto> restoreDisservice(UUID id) { // Changed ID type to UUID
        return disserviceRepository.findById(id)
                .map(disservice -> {
                    disservice.setStatus(DisserviceStatus.ACTIVE); // Or a specific "RESTORED" status if defined
                    disservice.setResolvedAt(null);
                    disservice.setResolvedByUserId(null);
                    disservice.setResolvedByUsername(null);
                    disservice.setUpdatedAt(LocalDateTime.now());
                    return modelMapper.map(disserviceRepository.save(disservice), DisserviceDto.class);
                });
    }

    // DELETE
    public boolean deleteDisservice(UUID id) { // Changed ID type to UUID
        if (disserviceRepository.existsById(id)) {
            disserviceRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public void deleteDisservicesByNodeId(UUID nodeId) {
        disserviceRepository.deleteByNodeId(nodeId);
    }

    // UTILITY
    public long getTotalDisserviceCount() {
        return disserviceRepository.count();
    }

    public long getActiveDisserviceCount() {
        return disserviceRepository.countByStatus(DisserviceStatus.ACTIVE);
    }

    public long getDisserviceCountByType(DisserviceType type) {
        return disserviceRepository.countByDisserviceType(type);
    }

    public List<DisserviceDto> getDisservicesExpectedToResolveSoon(LocalDateTime cutoffDate) {
        return disserviceRepository.findByExpectedResolutionAtBeforeAndStatus(cutoffDate, DisserviceStatus.ACTIVE).stream()
                .map(disservice -> modelMapper.map(disservice, DisserviceDto.class))
                .collect(Collectors.toList());
    }
}
