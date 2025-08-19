package com.noms.controller;

import com.noms.dto.AlertDto;
import com.noms.enums.AlertSeverity;
import com.noms.enums.AlertStatus;
import com.noms.service.AlertService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/alerts")
@Tag(name = "Alerts Controller", description = "APIs for alert management")
@Validated
public class AlertController {

    private final AlertService alertService;

    public AlertController(AlertService alertService) {
        this.alertService = alertService;
    }

    // CREATE Operations
    @PostMapping
    @Operation(summary = "Create a new alert", description = "Creates a new alert in the system")
    public ResponseEntity<AlertDto> createAlert(@Valid @RequestBody AlertDto alertDto) {
        AlertDto createdAlert = alertService.createAlert(alertDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdAlert);
    }

    // READ Operations
    @GetMapping
    @Operation(summary = "Get all alerts", description = "Retrieves all alerts from the system")
    public ResponseEntity<List<AlertDto>> getAllAlerts() {
        List<AlertDto> alerts = alertService.getAllAlerts();
        return ResponseEntity.ok(alerts);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get alert by ID", description = "Retrieves an alert by its ID")
    public ResponseEntity<AlertDto> getAlertById(@Parameter(description = "Alert ID") @PathVariable UUID id) {
        Optional<AlertDto> alert = alertService.getAlertById(id);
        return alert.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/node/{nodeId}")
    @Operation(summary = "Get alerts by node ID", description = "Retrieves all alerts for a specific node")
    public ResponseEntity<List<AlertDto>> getAlertsByNodeId(@Parameter(description = "Node ID") @PathVariable UUID nodeId) {
        List<AlertDto> alerts = alertService.getAlertsByNodeId(nodeId);
        return ResponseEntity.ok(alerts);
    }

    @GetMapping("/boat/{boatId}")
    @Operation(summary = "Get alerts by boat ID", description = "Retrieves all alerts for a specific boat")
    public ResponseEntity<List<AlertDto>> getAlertsByBoatId(@Parameter(description = "Boat ID") @PathVariable UUID boatId) {
        List<AlertDto> alerts = alertService.getAlertsByBoatId(boatId);
        return ResponseEntity.ok(alerts);
    }

    @GetMapping("/status/{status}")
    @Operation(summary = "Get alerts by status", description = "Retrieves all alerts with a specific status")
    public ResponseEntity<List<AlertDto>> getAlertsByStatus(@Parameter(description = "Alert status") @PathVariable AlertStatus status) {
        List<AlertDto> alerts = alertService.getAlertsByStatus(status);
        return ResponseEntity.ok(alerts);
    }

    @GetMapping("/severity/{severity}")
    @Operation(summary = "Get alerts by severity", description = "Retrieves all alerts with a specific severity")
    public ResponseEntity<List<AlertDto>> getAlertsBySeverity(@Parameter(description = "Alert severity") @PathVariable AlertSeverity severity) {
        List<AlertDto> alerts = alertService.getAlertsBySeverity(severity);
        return ResponseEntity.ok(alerts);
    }

    @GetMapping("/active")
    @Operation(summary = "Get active alerts", description = "Retrieves all active alerts")
    public ResponseEntity<List<AlertDto>> getActiveAlerts() {
        List<AlertDto> alerts = alertService.getActiveAlerts();
        return ResponseEntity.ok(alerts);
    }

    // UPDATE Operations
    @PutMapping("/{id}/acknowledge")
    @Operation(summary = "Acknowledge alert", description = "Acknowledges an alert")
    public ResponseEntity<Void> acknowledgeAlert(@Parameter(description = "Alert ID") @PathVariable UUID id,
                                                @Parameter(description = "Acknowledged by user ID") @RequestParam UUID acknowledgedBy) {
        boolean acknowledged = alertService.acknowledgeAlert(id, acknowledgedBy);
        return acknowledged ? ResponseEntity.ok().build() : ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}/resolve")
    @Operation(summary = "Resolve alert", description = "Resolves an alert with resolution notes")
    public ResponseEntity<Void> resolveAlert(@Parameter(description = "Alert ID") @PathVariable UUID id,
                                            @Parameter(description = "Resolved by user ID") @RequestParam UUID resolvedBy,
                                            @Parameter(description = "Resolution notes") @RequestParam String resolutionNotes) {
        boolean resolved = alertService.resolveAlert(id, resolvedBy, resolutionNotes);
        return resolved ? ResponseEntity.ok().build() : ResponseEntity.notFound().build();
    }

    // DELETE Operations
    @DeleteMapping("/{id}")
    @Operation(summary = "Delete alert", description = "Deletes an alert from the system")
    public ResponseEntity<Void> deleteAlert(@Parameter(description = "Alert ID") @PathVariable UUID id) {
        alertService.deleteAlert(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/resolved")
    @Operation(summary = "Delete resolved alerts", description = "Deletes all resolved alerts")
    public ResponseEntity<Void> deleteResolvedAlerts() {
        alertService.deleteResolvedAlerts();
        return ResponseEntity.noContent().build();
    }

    // UTILITY Operations
    @GetMapping("/count/active")
    @Operation(summary = "Get active alert count", description = "Returns the number of active alerts")
    public ResponseEntity<Long> getActiveAlertCount() {
        long count = alertService.getActiveAlertCount();
        return ResponseEntity.ok(count);
    }

    @GetMapping("/count/critical")
    @Operation(summary = "Get critical alert count", description = "Returns the number of critical alerts")
    public ResponseEntity<Long> getCriticalAlertCount() {
        long count = alertService.getCriticalAlertCount();
        return ResponseEntity.ok(count);
    }
}
