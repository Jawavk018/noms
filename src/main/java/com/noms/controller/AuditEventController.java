package com.noms.controller;

import com.noms.dto.AuditEventDto;
import com.noms.service.AuditEventService;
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

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/audit-events")
@Tag(name = "Audit Events", description = "API for retrieving system and user audit events")
public class AuditEventController {

    private final AuditEventService auditEventService;

    public AuditEventController(AuditEventService auditEventService) {
        this.auditEventService = auditEventService;
    }

    @Operation(summary = "Create a new audit event", responses = {
            @ApiResponse(responseCode = "201", description = "Audit event created successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = AuditEventDto.class))),
            @ApiResponse(responseCode = "400", description = "Invalid input")
    })
    @PostMapping
    public ResponseEntity<AuditEventDto> createAuditEvent(@Valid @RequestBody AuditEventDto auditEventDto) {
        AuditEventDto createdEvent = auditEventService.createAuditEvent(auditEventDto);
        return new ResponseEntity<>(createdEvent, HttpStatus.CREATED);
    }

    @Operation(summary = "Get all audit events", responses = {
            @ApiResponse(responseCode = "200", description = "List of all audit events",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = AuditEventDto.class)))
    })
    @GetMapping
    public ResponseEntity<List<AuditEventDto>> getAllAuditEvents() {
        List<AuditEventDto> events = auditEventService.getAllAuditEvents();
        return ResponseEntity.ok(events);
    }

    @Operation(summary = "Get audit event by ID", responses = {
            @ApiResponse(responseCode = "200", description = "Audit event found",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = AuditEventDto.class))),
            @ApiResponse(responseCode = "404", description = "Audit event not found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<AuditEventDto> getAuditEventById(
            @Parameter(description = "ID of the audit event to retrieve", required = true) @PathVariable UUID id) {
        return auditEventService.getAuditEventById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Operation(summary = "Get audit events by user ID", responses = {
            @ApiResponse(responseCode = "200", description = "List of audit events for the specified user",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = AuditEventDto.class)))
    })
    @GetMapping("/by-user/{userId}")
    public ResponseEntity<List<AuditEventDto>> getAuditEventsByUserId(
            @Parameter(description = "ID of the user to retrieve audit events for", required = true) @PathVariable UUID userId) {
        List<AuditEventDto> events = auditEventService.getAuditEventsByUserId(userId);
        return ResponseEntity.ok(events);
    }

    @Operation(summary = "Get audit events by event type", responses = {
            @ApiResponse(responseCode = "200", description = "List of audit events with the specified type",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = AuditEventDto.class)))
    })
    @GetMapping("/by-type/{eventType}")
    public ResponseEntity<List<AuditEventDto>> getAuditEventsByEventType(
            @Parameter(description = "Type of the event (e.g., LOGIN_SUCCESS, USER_CREATED)", required = true) @PathVariable String eventType) {
        List<AuditEventDto> events = auditEventService.getAuditEventsByEventType(eventType);
        return ResponseEntity.ok(events);
    }

    @Operation(summary = "Get audit events within a time range", responses = {
            @ApiResponse(responseCode = "200", description = "List of audit events within the specified time range",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = AuditEventDto.class))),
            @ApiResponse(responseCode = "400", description = "Invalid date format")
    })
    @GetMapping("/by-time-range")
    public ResponseEntity<List<AuditEventDto>> getAuditEventsByTimestampBetween(
            @Parameter(description = "Start date-time (ISO 8601 format, e.g., 2023-01-01T00:00:00)", required = true) @RequestParam String start,
            @Parameter(description = "End date-time (ISO 8601 format, e.g., 2023-01-31T23:59:59)", required = true) @RequestParam String end) {
        try {
            LocalDateTime startDate = LocalDateTime.parse(start);
            LocalDateTime endDate = LocalDateTime.parse(end);
            List<AuditEventDto> events = auditEventService.getAuditEventsByTimestampBetween(startDate, endDate);
            return ResponseEntity.ok(events);
        } catch (java.time.format.DateTimeParseException e) {
            return ResponseEntity.badRequest().body(null); // Or a more descriptive error
        }
    }

    @Operation(summary = "Get audit events by entity type and ID", responses = {
            @ApiResponse(responseCode = "200", description = "List of audit events for the specified entity",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = AuditEventDto.class)))
    })
    @GetMapping("/by-entity/{entityType}/{entityId}")
    public ResponseEntity<List<AuditEventDto>> getAuditEventsByEntity(
            @Parameter(description = "Type of the entity (e.g., USER, BOAT)", required = true) @PathVariable String entityType,
            @Parameter(description = "ID of the entity", required = true) @PathVariable UUID entityId) {
        List<AuditEventDto> events = auditEventService.getAuditEventsByEntity(entityType, entityId);
        return ResponseEntity.ok(events);
    }
}
