package com.noms.service;

import com.noms.dto.AuditEventDto;
import com.noms.entity.AuditEvent;
import com.noms.repository.AuditEventRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
public class AuditEventService {

    private final AuditEventRepository auditEventRepository;
    private final ModelMapper modelMapper;

    public AuditEventService(AuditEventRepository auditEventRepository, ModelMapper modelMapper) {
        this.auditEventRepository = auditEventRepository;
        this.modelMapper = modelMapper;
    }

    /**
     * Create a new audit event.
     */
    public AuditEventDto createAuditEvent(AuditEventDto auditEventDto) {
        AuditEvent auditEvent = modelMapper.map(auditEventDto, AuditEvent.class);
        auditEvent.setId(null); // Ensure new entity
        auditEvent.setTimestamp(LocalDateTime.now()); // Set timestamp on creation
        AuditEvent savedEvent = auditEventRepository.save(auditEvent);
        return modelMapper.map(savedEvent, AuditEventDto.class);
    }

    /**
     * Get all audit events.
     */
    public List<AuditEventDto> getAllAuditEvents() {
        return auditEventRepository.findAll().stream()
                .map(event -> modelMapper.map(event, AuditEventDto.class))
                .collect(Collectors.toList());
    }

    /**
     * Get audit event by ID.
     */
    public Optional<AuditEventDto> getAuditEventById(UUID id) {
        return auditEventRepository.findById(id)
                .map(event -> modelMapper.map(event, AuditEventDto.class));
    }

    /**
     * Get audit events by user ID.
     */
    public List<AuditEventDto> getAuditEventsByUserId(UUID userId) {
        return auditEventRepository.findByUserId(userId).stream()
                .map(event -> modelMapper.map(event, AuditEventDto.class))
                .collect(Collectors.toList());
    }

    /**
     * Get audit events by event type.
     */
    public List<AuditEventDto> getAuditEventsByEventType(String eventType) {
        return auditEventRepository.findByEventType(eventType).stream()
                .map(event -> modelMapper.map(event, AuditEventDto.class))
                .collect(Collectors.toList());
    }

    /**
     * Get audit events within a specific time range.
     */
    public List<AuditEventDto> getAuditEventsByTimestampBetween(LocalDateTime start, LocalDateTime end) {
        return auditEventRepository.findByTimestampBetween(start, end).stream()
                .map(event -> modelMapper.map(event, AuditEventDto.class))
                .collect(Collectors.toList());
    }

    /**
     * Get audit events by entity type and ID.
     */
    public List<AuditEventDto> getAuditEventsByEntity(String entityType, UUID entityId) {
        return auditEventRepository.findByEntityTypeAndEntityId(entityType, entityId).stream()
                .map(event -> modelMapper.map(event, AuditEventDto.class))
                .collect(Collectors.toList());
    }

    // Audit events are typically read-only after creation, so no update/delete methods are provided.
    // If deletion is needed for data retention policies, it would be a batch operation, not by ID.
}
