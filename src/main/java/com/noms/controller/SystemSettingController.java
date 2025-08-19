package com.noms.controller;

import com.noms.dto.SystemSettingDto;
import com.noms.service.SystemSettingService;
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
import java.util.UUID; // ADDED: Import UUID

@RestController
@RequestMapping("/api/v1/system-settings")
@Tag(name = "System Settings Management", description = "API for managing global system configurations")
public class SystemSettingController {

    private final SystemSettingService systemSettingService;

    public SystemSettingController(SystemSettingService systemSettingService) {
        this.systemSettingService = systemSettingService;
    }

    @Operation(summary = "Create a new system setting", responses = {
            @ApiResponse(responseCode = "201", description = "System setting created successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = SystemSettingDto.class))),
            @ApiResponse(responseCode = "400", description = "Invalid system setting data")
    })
    @PostMapping
    public ResponseEntity<SystemSettingDto> createSystemSetting(@Valid @RequestBody SystemSettingDto systemSettingDto) {
        SystemSettingDto createdSetting = systemSettingService.createSystemSetting(systemSettingDto);
        return new ResponseEntity<>(createdSetting, HttpStatus.CREATED);
    }

    @Operation(summary = "Get all system settings", responses = {
            @ApiResponse(responseCode = "200", description = "List of all system settings",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = SystemSettingDto.class)))
    })
    @GetMapping
    public ResponseEntity<List<SystemSettingDto>> getAllSystemSettings() {
        List<SystemSettingDto> settings = systemSettingService.getAllSystemSettings();
        return ResponseEntity.ok(settings);
    }

    @Operation(summary = "Get system setting by ID", responses = {
            @ApiResponse(responseCode = "200", description = "System setting found",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = SystemSettingDto.class))),
            @ApiResponse(responseCode = "404", description = "System setting not found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<SystemSettingDto> getSystemSettingById(@Parameter(description = "ID of the system setting to retrieve") @PathVariable UUID id) { // CHANGED: ID type to UUID
        return systemSettingService.getSystemSettingById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Get system setting by setting key", responses = {
            @ApiResponse(responseCode = "200", description = "System setting found",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = SystemSettingDto.class))),
            @ApiResponse(responseCode = "404", description = "System setting not found")
    })
    @GetMapping("/by-key/{settingKey}")
    public ResponseEntity<SystemSettingDto> getSystemSettingByKey(@Parameter(description = "Key of the setting") @PathVariable String settingKey) {
        return systemSettingService.getSystemSettingByKey(settingKey)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Update an existing system setting", responses = {
            @ApiResponse(responseCode = "200", description = "System setting updated successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = SystemSettingDto.class))),
            @ApiResponse(responseCode = "400", description = "Invalid system setting data"),
            @ApiResponse(responseCode = "404", description = "System setting not found")
    })
    @PutMapping("/{id}")
    public ResponseEntity<SystemSettingDto> updateSystemSetting(@Parameter(description = "ID of the system setting to update") @PathVariable UUID id, // CHANGED: ID type to UUID
                                                               @Valid @RequestBody SystemSettingDto systemSettingDto) {
        return systemSettingService.updateSystemSetting(id, systemSettingDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Partially update an existing system setting", responses = {
            @ApiResponse(responseCode = "200", description = "System setting partially updated successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = SystemSettingDto.class))),
            @ApiResponse(responseCode = "404", description = "System setting not found")
    })
    @PatchMapping("/{id}")
    public ResponseEntity<SystemSettingDto> partialUpdateSystemSetting(@Parameter(description = "ID of the system setting to partially update") @PathVariable UUID id, // CHANGED: ID type to UUID
                                                                      @RequestBody SystemSettingDto systemSettingDto) {
        return systemSettingService.partialUpdateSystemSetting(id, systemSettingDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Delete a system setting by ID", responses = {
            @ApiResponse(responseCode = "204", description = "System setting deleted successfully"),
            @ApiResponse(responseCode = "404", description = "System setting not found")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSystemSetting(@Parameter(description = "ID of the system setting to delete") @PathVariable UUID id) { // CHANGED: ID type to UUID
        if (systemSettingService.deleteSystemSetting(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
