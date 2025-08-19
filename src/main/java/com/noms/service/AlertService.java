package com.noms.service;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.noms.dto.AlertDto;
import com.noms.entity.Alert;
import com.noms.enums.AlertSeverity;
import com.noms.enums.AlertStatus;
import com.noms.repository.AlertRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
public class AlertService {

    private final AlertRepository alertRepository;
    private final ModelMapper modelMapper;

    public AlertService(AlertRepository alertRepository, ModelMapper modelMapper) {
        this.alertRepository = alertRepository;
        this.modelMapper = modelMapper;
    }

    // CREATE
    public AlertDto createAlert(AlertDto alertDto) {
        Alert alert = convertToEntity(alertDto);
        alert.setId(null);
        alert.setStatus(AlertStatus.ACTIVE);
        alert.setTriggeredAt(LocalDateTime.now());
        alert.setCreatedAt(LocalDateTime.now());
        alert.setUpdatedAt(LocalDateTime.now());
        Alert saved = alertRepository.save(alert);
        return convertToDto(saved);
    }

    // READ
    public List<AlertDto> getAllAlerts() {
        return alertRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public Optional<AlertDto> getAlertById(UUID id) {
        return alertRepository.findById(id).map(this::convertToDto);
    }

    public List<AlertDto> getAlertsByNodeId(UUID nodeId) {
        return alertRepository.findByNodeId(nodeId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public List<AlertDto> getAlertsByStatus(AlertStatus status) {
        return alertRepository.findByStatus(status).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public List<AlertDto> getAlertsBySeverity(AlertSeverity severity) {
        return alertRepository.findBySeverity(severity).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public List<AlertDto> getActiveAlerts() {
        return alertRepository.findByStatus(AlertStatus.ACTIVE).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public List<AlertDto> getAlertsByBoatId(UUID boatId) {
        return alertRepository.findByBoatId(boatId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    // UPDATE
    public boolean acknowledgeAlert(UUID id, UUID acknowledgedBy) {
        return alertRepository.findById(id)
                .map(alert -> {
                    alert.setStatus(AlertStatus.ACKNOWLEDGED);
                    alert.setAcknowledgedAt(LocalDateTime.now());
                    alert.setAcknowledgedBy(acknowledgedBy);
                    alert.setUpdatedAt(LocalDateTime.now());
                    alertRepository.save(alert);
                    return true;
                }).orElse(false);
    }

    public boolean resolveAlert(UUID id, UUID resolvedBy, String resolutionNotes) {
        return alertRepository.findById(id)
                .map(alert -> {
                    alert.setStatus(AlertStatus.RESOLVED);
                    alert.setResolvedAt(LocalDateTime.now());
                    alert.setResolvedBy(resolvedBy);
                    alert.setResolutionNotes(resolutionNotes);
                    alert.setUpdatedAt(LocalDateTime.now());
                    alertRepository.save(alert);
                    return true;
                }).orElse(false);
    }

    // DELETE
    public void deleteAlert(UUID id) {
        alertRepository.deleteById(id);
    }

    public void deleteResolvedAlerts() {
        alertRepository.deleteByStatus(AlertStatus.RESOLVED);
    }

    // UTILITY
    public long getActiveAlertCount() {
        return alertRepository.countByStatus(AlertStatus.ACTIVE);
    }

    public long getCriticalAlertCount() {
        return alertRepository.countBySeverity(AlertSeverity.CRITICAL);
    }

    private AlertDto convertToDto(Alert alert) {
        return modelMapper.map(alert, AlertDto.class);
    }

    private Alert convertToEntity(AlertDto alertDto) {
        return modelMapper.map(alertDto, Alert.class);
    }
}
