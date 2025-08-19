package com.noms.service;

import com.noms.dto.IncidentDto;
import com.noms.entity.Incident;
import com.noms.enums.IncidentSeverity;
import com.noms.enums.IncidentStatus;
import com.noms.enums.IncidentType;
import com.noms.repository.IncidentRepository;
import com.noms.repository.UserRepository;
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
public class IncidentService {

    private final IncidentRepository incidentRepository;
    private final UserRepository userRepository;
    private final ModelMapper modelMapper;

    public IncidentService(IncidentRepository incidentRepository, UserRepository userRepository, ModelMapper modelMapper) {
        this.incidentRepository = incidentRepository;
        this.userRepository = userRepository;
        this.modelMapper = modelMapper;
    }

    /**
     * Create a new incident.
     */
    public IncidentDto createIncident(IncidentDto incidentDto) {
        Incident incident = modelMapper.map(incidentDto, Incident.class);
        incident.setId(null); // Ensure new entity
        incident.setReportedAt(LocalDateTime.now());
        incident.setStatus(IncidentStatus.PENDING); // Default status

        // Set operator name if operatorId is provided
        if (incident.getOperatorId() != null) {
            userRepository.findById(incident.getOperatorId()).ifPresent(user -> incident.setOperatorName(user.getFirstName() + " " + user.getLastName()));
        }

        Incident savedIncident = incidentRepository.save(incident);
        return modelMapper.map(savedIncident, IncidentDto.class);
    }

    /**
     * Get all incidents.
     */
    public List<IncidentDto> getAllIncidents() {
        return incidentRepository.findAll().stream()
                .map(incident -> modelMapper.map(incident, IncidentDto.class))
                .collect(Collectors.toList());
    }

    /**
     * Get incident by ID.
     */
    public Optional<IncidentDto> getIncidentById(UUID id) {
        return incidentRepository.findById(id)
                .map(incident -> modelMapper.map(incident, IncidentDto.class));
    }

    /**
     * Get incidents by boat ID.
     */
    public List<IncidentDto> getIncidentsByBoatId(UUID boatId) {
        return incidentRepository.findByBoatId(boatId).stream()
                .map(incident -> modelMapper.map(incident, IncidentDto.class))
                .collect(Collectors.toList());
    }

    /**
     * Get incidents by status.
     */
    public List<IncidentDto> getIncidentsByStatus(IncidentStatus status) {
        return incidentRepository.findByStatus(status).stream()
                .map(incident -> modelMapper.map(incident, IncidentDto.class))
                .collect(Collectors.toList());
    }

    /**
     * Get incidents by severity.
     */
    public List<IncidentDto> getIncidentsBySeverity(IncidentSeverity severity) {
        return incidentRepository.findBySeverity(severity).stream()
                .map(incident -> modelMapper.map(incident, IncidentDto.class))
                .collect(Collectors.toList());
    }

    /**
     * Get incidents by type.
     */
    public List<IncidentDto> getIncidentsByType(IncidentType type) {
        return incidentRepository.findByIncidentType(type).stream()
                .map(incident -> modelMapper.map(incident, IncidentDto.class))
                .collect(Collectors.toList());
    }

    /**
     * Update an existing incident.
     */
    public Optional<IncidentDto> updateIncident(UUID id, IncidentDto incidentDto) {
        return incidentRepository.findById(id)
                .map(existingIncident -> {
                    existingIncident.setIncidentType(incidentDto.getIncidentType());
                    existingIncident.setBoatId(incidentDto.getBoatId());
                    existingIncident.setBoatName(incidentDto.getBoatName());
                    existingIncident.setLocationLat(incidentDto.getLocationLat());
                    existingIncident.setLocationLng(incidentDto.getLocationLng());
                    existingIncident.setPeopleInvolved(incidentDto.getPeopleInvolved());
                    existingIncident.setSeverity(incidentDto.getSeverity());
                    existingIncident.setStatus(incidentDto.getStatus());
                    existingIncident.setOperatorId(incidentDto.getOperatorId());
                    existingIncident.setOperatorName(incidentDto.getOperatorName());
                    existingIncident.setResolvedAt(incidentDto.getResolvedAt());
                    existingIncident.setDescription(incidentDto.getDescription());

                    // Update operator name if operatorId changes
                    if (incidentDto.getOperatorId() != null && !incidentDto.getOperatorId().equals(existingIncident.getOperatorId())) {
                        userRepository.findById(incidentDto.getOperatorId()).ifPresent(user -> existingIncident.setOperatorName(user.getFirstName() + " " + user.getLastName()));
                    } else if (incidentDto.getOperatorId() == null) {
                        existingIncident.setOperatorName(null);
                    }

                    Incident updatedIncident = incidentRepository.save(existingIncident);
                    return modelMapper.map(updatedIncident, IncidentDto.class);
                });
    }

    /**
     * Partially update an existing incident.
     */
    public Optional<IncidentDto> partialUpdateIncident(UUID id, IncidentDto incidentDto) {
        return incidentRepository.findById(id)
                .map(existingIncident -> {
                    if (incidentDto.getIncidentType() != null) {
                        existingIncident.setIncidentType(incidentDto.getIncidentType());
                    }
                    if (incidentDto.getBoatId() != null) {
                        existingIncident.setBoatId(incidentDto.getBoatId());
                    }
                    if (incidentDto.getBoatName() != null) {
                        existingIncident.setBoatName(incidentDto.getBoatName());
                    }
                    if (incidentDto.getLocationLat() != null) {
                        existingIncident.setLocationLat(incidentDto.getLocationLat());
                    }
                    if (incidentDto.getLocationLng() != null) {
                        existingIncident.setLocationLng(incidentDto.getLocationLng());
                    }
                    if (incidentDto.getPeopleInvolved() != null) {
                        existingIncident.setPeopleInvolved(incidentDto.getPeopleInvolved());
                    }
                    if (incidentDto.getSeverity() != null) {
                        existingIncident.setSeverity(incidentDto.getSeverity());
                    }
                    if (incidentDto.getStatus() != null) {
                        existingIncident.setStatus(incidentDto.getStatus());
                    }
                    if (incidentDto.getOperatorId() != null) {
                        existingIncident.setOperatorId(incidentDto.getOperatorId());
                        userRepository.findById(incidentDto.getOperatorId()).ifPresent(user -> existingIncident.setOperatorName(user.getFirstName() + " " + user.getLastName()));
                    } else if (incidentDto.getOperatorId() == null && existingIncident.getOperatorId() != null) {
                        existingIncident.setOperatorId(null);
                        existingIncident.setOperatorName(null);
                    }
                    if (incidentDto.getResolvedAt() != null) {
                        existingIncident.setResolvedAt(incidentDto.getResolvedAt());
                    }
                    if (incidentDto.getDescription() != null) {
                        existingIncident.setDescription(incidentDto.getDescription());
                    }
                    Incident updatedIncident = incidentRepository.save(existingIncident);
                    return modelMapper.map(updatedIncident, IncidentDto.class);
                });
    }

    /**
     * Assign an operator to an incident.
     */
    public Optional<IncidentDto> assignOperator(UUID incidentId, UUID operatorId) {
        return incidentRepository.findById(incidentId)
                .map(incident -> {
                    incident.setOperatorId(operatorId);
                    userRepository.findById(operatorId).ifPresent(user -> incident.setOperatorName(user.getFirstName() + " " + user.getLastName()));
                    if (incident.getStatus() == IncidentStatus.PENDING) {
                        incident.setStatus(IncidentStatus.ASSIGNED);
                    }
                    Incident updatedIncident = incidentRepository.save(incident);
                    return modelMapper.map(updatedIncident, IncidentDto.class);
                });
    }

    /**
     * Update the status of an incident.
     */
    public Optional<IncidentDto> updateIncidentStatus(UUID incidentId, IncidentStatus newStatus) {
        return incidentRepository.findById(incidentId)
                .map(incident -> {
                    incident.setStatus(newStatus);
                    if (newStatus == IncidentStatus.RESOLVED) {
                        incident.setResolvedAt(LocalDateTime.now());
                    } else if (incident.getResolvedAt() != null && newStatus != IncidentStatus.RESOLVED) {
                        incident.setResolvedAt(null); // Clear resolved time if status changes from resolved
                    }
                    Incident updatedIncident = incidentRepository.save(incident);
                    return modelMapper.map(updatedIncident, IncidentDto.class);
                });
    }

    /**
     * Delete an incident by ID.
     */
    public boolean deleteIncident(UUID id) {
        if (incidentRepository.existsById(id)) {
            incidentRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
