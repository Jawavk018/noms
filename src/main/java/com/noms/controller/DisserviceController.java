package com.noms.controller;

import com.noms.dto.DisserviceDto;
import com.noms.enums.DisserviceStatus;
import com.noms.enums.DisserviceType;
import com.noms.service.DisserviceService;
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
@RequestMapping("/api/v1/disservices")
@Tag(name = "H&S Disservice Management", description = "API for managing Health & Safety Disservices/Outages")
public class DisserviceController {

    private final DisserviceService disserviceService;

    public DisserviceController(DisserviceService disserviceService) {
        this.disserviceService = disserviceService;
    }

    @Operation(summary = "Get all disservices", responses = {
            @ApiResponse(responseCode = "200", description = "List of all H&S disservice logs",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = DisserviceDto.class)))
    })
    @GetMapping
    public ResponseEntity<List<DisserviceDto>> getAllDisservices() {
        List<DisserviceDto> disservices = disserviceService.getAllDisservices();
        return ResponseEntity.ok(disservices);
    }

    @Operation(summary = "Get disservice by ID", responses = {
            @ApiResponse(responseCode = "200", description = "H&S disservice log found",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = DisserviceDto.class))),
            @ApiResponse(responseCode = "404", description = "H&S disservice log not found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<DisserviceDto> getDisserviceById(
            @Parameter(description = "ID of the disservice log to retrieve", required = true) @PathVariable UUID id) { // Changed ID type to UUID
        return disserviceService.getDisserviceById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Operation(summary = "Create a new disservice log", responses = {
            @ApiResponse(responseCode = "201", description = "H&S disservice log created successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = DisserviceDto.class))),
            @ApiResponse(responseCode = "400", description = "Invalid input")
    })
    @PostMapping
    public ResponseEntity<DisserviceDto> createDisservice(@Valid @RequestBody DisserviceDto disserviceDto) {
        DisserviceDto createdDisservice = disserviceService.createDisservice(disserviceDto);
        return new ResponseEntity<>(createdDisservice, HttpStatus.CREATED);
    }

    @Operation(summary = "Update an existing disservice log", responses = {
            @ApiResponse(responseCode = "200", description = "H&S disservice log updated successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = DisserviceDto.class))),
            @ApiResponse(responseCode = "404", description = "H&S disservice log not found"),
            @ApiResponse(responseCode = "400", description = "Invalid input")
    })
    @PutMapping("/{id}")
    public ResponseEntity<DisserviceDto> updateDisservice(
            @Parameter(description = "ID of the disservice log to update", required = true) @PathVariable UUID id, // Changed ID type to UUID
            @Valid @RequestBody DisserviceDto disserviceDto) {
        return disserviceService.updateDisservice(id, disserviceDto)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Operation(summary = "Delete a disservice log", responses = {
            @ApiResponse(responseCode = "204", description = "H&S disservice log deleted successfully"),
            @ApiResponse(responseCode = "404", description = "H&S disservice log not found")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDisservice(
            @Parameter(description = "ID of the disservice log to delete", required = true) @PathVariable UUID id) { // Changed ID type to UUID
        if (disserviceService.deleteDisservice(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    @Operation(summary = "Get disservices by status", description = "Retrieve disservice logs filtered by their status (e.g., ACTIVE, RESOLVED, SCHEDULED, CANCELLED)", responses = {
            @ApiResponse(responseCode = "200", description = "List of disservices by status",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = DisserviceDto.class))),
            @ApiResponse(responseCode = "400", description = "Invalid status type")
    })
    @GetMapping("/by-status/{status}")
    public ResponseEntity<List<DisserviceDto>> getDisservicesByStatus(
            @Parameter(description = "Status of the disservice (ACTIVE, RESOLVED, SCHEDULED, CANCELLED)", required = true) @PathVariable String status) {
        try {
            DisserviceStatus disserviceStatus = DisserviceStatus.valueOf(status.toUpperCase());
            List<DisserviceDto> disservices = disserviceService.getDisservicesByStatus(disserviceStatus);
            return ResponseEntity.ok(disservices);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @Operation(summary = "Get disservices by type", description = "Retrieve disservice logs filtered by their type (e.g., HARDWARE_FAILURE, SOFTWARE_BUG)", responses = {
            @ApiResponse(responseCode = "200", description = "List of disservices by type",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = DisserviceDto.class))),
            @ApiResponse(responseCode = "400", description = "Invalid type")
    })
    @GetMapping("/by-type/{type}")
    public ResponseEntity<List<DisserviceDto>> getDisservicesByType(
            @Parameter(description = "Type of the disservice (HARDWARE_FAILURE, SOFTWARE_BUG, NETWORK_OUTAGE, POWER_OUTAGE, MAINTENANCE, OTHER)", required = true) @PathVariable String type) {
        try {
            DisserviceType disserviceType = DisserviceType.valueOf(type.toUpperCase());
            List<DisserviceDto> disservices = disserviceService.getDisservicesByType(disserviceType);
            return ResponseEntity.ok(disservices);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @Operation(summary = "Restore a resolved disservice", responses = {
            @ApiResponse(responseCode = "200", description = "Disservice restored successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = DisserviceDto.class))),
            @ApiResponse(responseCode = "404", description = "Disservice not found")
    })
    @PutMapping("/{id}/restore")
    public ResponseEntity<DisserviceDto> restoreDisservice(
            @Parameter(description = "ID of the disservice to restore", required = true) @PathVariable UUID id) { // Changed ID type to UUID
        return disserviceService.restoreDisservice(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
