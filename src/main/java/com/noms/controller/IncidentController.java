package com.noms.controller;

import com.noms.dto.IncidentDto;
import com.noms.enums.IncidentSeverity;
import com.noms.enums.IncidentStatus;
import com.noms.enums.IncidentType;
import com.noms.service.IncidentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/incidents")
@Tag(name = "Incidents", description = "API for managing human safety incidents (SOS calls, HLSD alerts)")
public class IncidentController {

    private final IncidentService incidentService;

    public IncidentController(IncidentService incidentService) {
        this.incidentService = incidentService;
    }

    @Operation(summary = "Create a new incident", responses = {
            @ApiResponse(responseCode = "201", description = "Incident created successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = IncidentDto.class))),
            @ApiResponse(responseCode = "400", description = "Invalid input")
    })
    @PostMapping
    public ResponseEntity<IncidentDto> createIncident(@Valid @RequestBody IncidentDto incidentDto) {
        IncidentDto createdIncident = incidentService.createIncident(incidentDto);
        return new ResponseEntity<>(createdIncident, HttpStatus.CREATED);
    }

    @Operation(summary = "Get all incidents", responses = {
            @ApiResponse(responseCode = "200", description = "List of all incidents",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = IncidentDto.class)))
    })
    @GetMapping
    public ResponseEntity<List<IncidentDto>> getAllIncidents() {
        List<IncidentDto> incidents = incidentService.getAllIncidents();
        return ResponseEntity.ok(incidents);
    }

    @Operation(summary = "Get incident by ID", responses = {
            @ApiResponse(responseCode = "200", description = "Incident found",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = IncidentDto.class))),
            @ApiResponse(responseCode = "404", description = "Incident not found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<IncidentDto> getIncidentById(
            @Parameter(description = "ID of the incident to retrieve", required = true) @PathVariable UUID id) {
        return incidentService.getIncidentById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Operation(summary = "Get incidents by boat ID", responses = {
            @ApiResponse(responseCode = "200", description = "List of incidents for the specified boat",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = IncidentDto.class)))
    })
    @GetMapping("/by-boat/{boatId}")
    public ResponseEntity<List<IncidentDto>> getIncidentsByBoatId(
            @Parameter(description = "ID of the boat to retrieve incidents for", required = true) @PathVariable UUID boatId) {
        List<IncidentDto> incidents = incidentService.getIncidentsByBoatId(boatId);
        return ResponseEntity.ok(incidents);
    }

    @Operation(summary = "Get incidents by status", responses = {
            @ApiResponse(responseCode = "200", description = "List of incidents with the specified status",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = IncidentDto.class))),
            @ApiResponse(responseCode = "400", description = "Invalid status type")
    })
    @GetMapping("/by-status/{status}")
    public ResponseEntity<List<IncidentDto>> getIncidentsByStatus(
            @Parameter(description = "Status of the incident (PENDING, ASSIGNED, IN_PROGRESS, RESOLVED, CLOSED, ESCALATED)", required = true) @PathVariable String status) {
        try {
            IncidentStatus incidentStatus = IncidentStatus.valueOf(status.toUpperCase());
            List<IncidentDto> incidents = incidentService.getIncidentsByStatus(incidentStatus);
            return ResponseEntity.ok(incidents);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @Operation(summary = "Get incidents by severity", responses = {
            @ApiResponse(responseCode = "200", description = "List of incidents with the specified severity",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = IncidentDto.class))),
            @ApiResponse(responseCode = "400", description = "Invalid severity type")
    })
    @GetMapping("/by-severity/{severity}")
    public ResponseEntity<List<IncidentDto>> getIncidentsBySeverity(
            @Parameter(description = "Severity of the incident (LOW, MEDIUM, HIGH, CRITICAL)", required = true) @PathVariable String severity) {
        try {
            IncidentSeverity incidentSeverity = IncidentSeverity.valueOf(severity.toUpperCase());
            List<IncidentDto> incidents = incidentService.getIncidentsBySeverity(incidentSeverity);
            return ResponseEntity.ok(incidents);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @Operation(summary = "Get incidents by type", responses = {
            @ApiResponse(responseCode = "200", description = "List of incidents with the specified type",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = IncidentDto.class))),
            @ApiResponse(responseCode = "400", description = "Invalid incident type")
    })
    @GetMapping("/by-type/{type}")
    public ResponseEntity<List<IncidentDto>> getIncidentsByType(
            @Parameter(description = "Type of the incident (SOS_CALL, HLSD_DEVICE_ALERT, MEDICAL_EMERGENCY, FIRE, COLLISION, OTHER)", required = true) @PathVariable String type) {
        try {
            IncidentType incidentType = IncidentType.valueOf(type.toUpperCase());
            List<IncidentDto> incidents = incidentService.getIncidentsByType(incidentType);
            return ResponseEntity.ok(incidents);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @Operation(summary = "Update an existing incident", responses = {
            @ApiResponse(responseCode = "200", description = "Incident updated successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = IncidentDto.class))),
            @ApiResponse(responseCode = "404", description = "Incident not found"),
            @ApiResponse(responseCode = "400", description = "Invalid input")
    })
    @PutMapping("/{id}")
    public ResponseEntity<IncidentDto> updateIncident(
            @Parameter(description = "ID of the incident to update", required = true) @PathVariable UUID id,
            @Valid @RequestBody IncidentDto incidentDto) {
        return incidentService.updateIncident(id, incidentDto)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Operation(summary = "Partially update an existing incident", responses = {
            @ApiResponse(responseCode = "200", description = "Incident partially updated successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = IncidentDto.class))),
            @ApiResponse(responseCode = "404", description = "Incident not found"),
            @ApiResponse(responseCode = "400", description = "Invalid input")
    })
    @PatchMapping("/{id}")
    public ResponseEntity<IncidentDto> partialUpdateIncident(
            @Parameter(description = "ID of the incident to partially update", required = true) @PathVariable UUID id,
            @RequestBody IncidentDto incidentDto) {
        return incidentService.partialUpdateIncident(id, incidentDto)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Operation(summary = "Assign an operator to an incident", responses = {
            @ApiResponse(responseCode = "200", description = "Operator assigned successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = IncidentDto.class))),
            @ApiResponse(responseCode = "404", description = "Incident or operator not found")
    })
    @PatchMapping("/{incidentId}/assign-operator/{operatorId}")
    public ResponseEntity<IncidentDto> assignOperator(
            @Parameter(description = "ID of the incident", required = true) @PathVariable UUID incidentId,
            @Parameter(description = "ID of the operator to assign", required = true) @PathVariable UUID operatorId) {
        return incidentService.assignOperator(incidentId, operatorId)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Operation(summary = "Update the status of an incident", responses = {
            @ApiResponse(responseCode = "200", description = "Incident status updated successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = IncidentDto.class))),
            @ApiResponse(responseCode = "404", description = "Incident not found"),
            @ApiResponse(responseCode = "400", description = "Invalid status type")
    })
    @PatchMapping("/{incidentId}/status/{newStatus}")
    public ResponseEntity<IncidentDto> updateIncidentStatus(
            @Parameter(description = "ID of the incident", required = true) @PathVariable UUID incidentId,
            @Parameter(description = "New status for the incident (PENDING, ASSIGNED, IN_PROGRESS, RESOLVED, CLOSED, ESCALATED)", required = true) @PathVariable String newStatus) {
        try {
            IncidentStatus status = IncidentStatus.valueOf(newStatus.toUpperCase());
            return incidentService.updateIncidentStatus(incidentId, status)
                    .map(ResponseEntity::ok)
                    .orElseGet(() -> ResponseEntity.notFound().build());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @Operation(summary = "Delete an incident by ID", responses = {
            @ApiResponse(responseCode = "204", description = "Incident deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Incident not found")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteIncident(
            @Parameter(description = "ID of the incident to delete", required = true) @PathVariable UUID id) {
        if (incidentService.deleteIncident(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
