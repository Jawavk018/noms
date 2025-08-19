package com.noms.controller;

import com.noms.dto.HlsdDeviceDto;
import com.noms.enums.HlsdDeviceType;
import com.noms.service.HlsdDeviceService;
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
@RequestMapping("/api/v1/hlsd-devices")
@Tag(name = "HLSD Device Management", description = "API for managing Human Life-Saving Devices")
public class HlsdDeviceController {

    private final HlsdDeviceService hlsdDeviceService;

    public HlsdDeviceController(HlsdDeviceService hlsdDeviceService) {
        this.hlsdDeviceService = hlsdDeviceService;
    }

    @Operation(summary = "Get all HLSD devices", responses = {
            @ApiResponse(responseCode = "200", description = "List of all HLSD devices",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = HlsdDeviceDto.class)))
    })
    @GetMapping
    public ResponseEntity<List<HlsdDeviceDto>> getAllHlsdDevices() {
        List<HlsdDeviceDto> devices = hlsdDeviceService.getAllHlsdDevices();
        return ResponseEntity.ok(devices);
    }

    @Operation(summary = "Get HLSD device by ID", responses = {
            @ApiResponse(responseCode = "200", description = "HLSD device found",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = HlsdDeviceDto.class))),
            @ApiResponse(responseCode = "404", description = "HLSD device not found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<HlsdDeviceDto> getHlsdDeviceById(
            @Parameter(description = "ID of the HLSD device to retrieve", required = true) @PathVariable UUID id) { // Changed ID type to UUID
        return hlsdDeviceService.getHlsdDeviceById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Operation(summary = "Create a new HLSD device", responses = {
            @ApiResponse(responseCode = "201", description = "HLSD device created successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = HlsdDeviceDto.class))),
            @ApiResponse(responseCode = "400", description = "Invalid input")
    })
    @PostMapping
    public ResponseEntity<HlsdDeviceDto> createHlsdDevice(@Valid @RequestBody HlsdDeviceDto hlsdDeviceDto) {
        HlsdDeviceDto createdDevice = hlsdDeviceService.createHlsdDevice(hlsdDeviceDto);
        return new ResponseEntity<>(createdDevice, HttpStatus.CREATED);
    }

    @Operation(summary = "Update an existing HLSD device", responses = {
            @ApiResponse(responseCode = "200", description = "HLSD device updated successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = HlsdDeviceDto.class))),
            @ApiResponse(responseCode = "404", description = "HLSD device not found"),
            @ApiResponse(responseCode = "400", description = "Invalid input")
    })
    @PutMapping("/{id}")
    public ResponseEntity<HlsdDeviceDto> updateHlsdDevice(
            @Parameter(description = "ID of the HLSD device to update", required = true) @PathVariable UUID id, // Changed ID type to UUID
            @Valid @RequestBody HlsdDeviceDto hlsdDeviceDto) {
        return hlsdDeviceService.updateHlsdDevice(id, hlsdDeviceDto)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Operation(summary = "Delete an HLSD device", responses = {
            @ApiResponse(responseCode = "204", description = "HLSD device deleted successfully"),
            @ApiResponse(responseCode = "404", description = "HLSD device not found")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteHlsdDevice(
            @Parameter(description = "ID of the HLSD device to delete", required = true) @PathVariable UUID id) { // Changed ID type to UUID
        if (hlsdDeviceService.deleteHlsdDevice(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    @Operation(summary = "Get HLSD devices by type", description = "Retrieve HLSD devices filtered by their type (e.g., TRACKER, VEST)", responses = {
            @ApiResponse(responseCode = "200", description = "List of HLSD devices by type",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = HlsdDeviceDto.class))),
            @ApiResponse(responseCode = "400", description = "Invalid device type")
    })
    @GetMapping("/by-type/{type}")
    public ResponseEntity<List<HlsdDeviceDto>> getHlsdDevicesByType(
            @Parameter(description = "Type of the HLSD device (TRACKER, VEST, BUOY, SENSOR)", required = true) @PathVariable String type) {
        try {
            HlsdDeviceType deviceType = HlsdDeviceType.valueOf(type.toUpperCase());
            List<HlsdDeviceDto> devices = hlsdDeviceService.getHlsdDevicesByType(deviceType);
            return ResponseEntity.ok(devices);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @Operation(summary = "Assign HLSD device to boat", responses = {
            @ApiResponse(responseCode = "200", description = "HLSD device assigned to boat successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = HlsdDeviceDto.class))),
            @ApiResponse(responseCode = "404", description = "Device or boat not found")
    })
    @PutMapping("/{deviceId}/assign-to-boat/{boatId}")
    public ResponseEntity<HlsdDeviceDto> assignHlsdDeviceToBoat(
            @Parameter(description = "ID of the HLSD device", required = true) @PathVariable UUID deviceId, // Changed ID type to UUID
            @Parameter(description = "ID of the boat to assign", required = true) @PathVariable UUID boatId) { // Changed ID type to UUID
        return hlsdDeviceService.assignHlsdDeviceToBoat(deviceId, boatId)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Operation(summary = "Unassign HLSD device from boat", responses = {
            @ApiResponse(responseCode = "200", description = "HLSD device unassigned from boat successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = HlsdDeviceDto.class))),
            @ApiResponse(responseCode = "404", description = "Device not found")
    })
    @PutMapping("/{deviceId}/unassign-from-boat")
    public ResponseEntity<HlsdDeviceDto> unassignHlsdDeviceFromBoat(
            @Parameter(description = "ID of the HLSD device", required = true) @PathVariable UUID deviceId) { // Changed ID type to UUID
        return hlsdDeviceService.unassignHlsdDevice(deviceId) // Corrected method name
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Operation(summary = "Assign HLSD device to user", responses = {
            @ApiResponse(responseCode = "200", description = "HLSD device assigned to user successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = HlsdDeviceDto.class))),
            @ApiResponse(responseCode = "404", description = "Device or user not found")
    })
    @PutMapping("/{deviceId}/assign-to-user/{userId}")
    public ResponseEntity<HlsdDeviceDto> assignHlsdDeviceToUser(
            @Parameter(description = "ID of the HLSD device", required = true) @PathVariable UUID deviceId,
            @Parameter(description = "ID of the user to assign", required = true) @PathVariable UUID userId) {
        return hlsdDeviceService.assignHlsdDeviceToUser(deviceId, userId)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Operation(summary = "Deactivate an HLSD device", responses = {
            @ApiResponse(responseCode = "200", description = "HLSD device deactivated successfully"),
            @ApiResponse(responseCode = "404", description = "HLSD device not found")
    })
    @PatchMapping("/{id}/deactivate")
    public ResponseEntity<Void> deactivateHlsdDevice(
            @Parameter(description = "ID of the HLSD device to deactivate", required = true) @PathVariable UUID id) {
        if (hlsdDeviceService.deactivateHlsdDevice(id)) {
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }

    @Operation(summary = "Activate an HLSD device", responses = {
            @ApiResponse(responseCode = "200", description = "HLSD device activated successfully"),
            @ApiResponse(responseCode = "404", description = "HLSD device not found")
    })
    @PatchMapping("/{id}/activate")
    public ResponseEntity<Void> activateHlsdDevice(
            @Parameter(description = "ID of the HLSD device to activate", required = true) @PathVariable UUID id) {
        if (hlsdDeviceService.activateHlsdDevice(id)) {
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}
