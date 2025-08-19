package com.noms.controller;

import com.noms.dto.BulletinDto;
import com.noms.enums.BulletinPriority;
import com.noms.enums.BulletinStatus;
import com.noms.service.BulletinService;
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
@RequestMapping("/api/v1/bulletins")
@Tag(name = "Bulletin Board Management", description = "API for managing bulletin board notices")
public class BulletinController {

    private final BulletinService bulletinService;

    public BulletinController(BulletinService bulletinService) {
        this.bulletinService = bulletinService;
    }

    @Operation(summary = "Get all bulletins", responses = {
            @ApiResponse(responseCode = "200", description = "List of all bulletin board notices",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = BulletinDto.class)))
    })
    @GetMapping
    public ResponseEntity<List<BulletinDto>> getAllBulletins() {
        List<BulletinDto> bulletins = bulletinService.getAllBulletins();
        return ResponseEntity.ok(bulletins);
    }

    @Operation(summary = "Get bulletin by ID", responses = {
            @ApiResponse(responseCode = "200", description = "Bulletin found",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = BulletinDto.class))),
            @ApiResponse(responseCode = "404", description = "Bulletin not found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<BulletinDto> getBulletinById(
            @Parameter(description = "ID of the bulletin to retrieve", required = true) @PathVariable UUID id) { // Changed ID type to UUID
        return bulletinService.getBulletinById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Operation(summary = "Create a new bulletin", responses = {
            @ApiResponse(responseCode = "201", description = "Bulletin created successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = BulletinDto.class))),
            @ApiResponse(responseCode = "400", description = "Invalid input")
    })
    @PostMapping
    public ResponseEntity<BulletinDto> createBulletin(@Valid @RequestBody BulletinDto bulletinDto) {
        BulletinDto createdBulletin = bulletinService.createBulletin(bulletinDto);
        return new ResponseEntity<>(createdBulletin, HttpStatus.CREATED);
    }

    @Operation(summary = "Update an existing bulletin", responses = {
            @ApiResponse(responseCode = "200", description = "Bulletin updated successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = BulletinDto.class))),
            @ApiResponse(responseCode = "404", description = "Bulletin not found"),
            @ApiResponse(responseCode = "400", description = "Invalid input")
    })
    @PutMapping("/{id}")
    public ResponseEntity<BulletinDto> updateBulletin(
            @Parameter(description = "ID of the bulletin to update", required = true) @PathVariable UUID id, // Changed ID type to UUID
            @Valid @RequestBody BulletinDto bulletinDto) {
        return bulletinService.updateBulletin(id, bulletinDto)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Operation(summary = "Delete a bulletin", responses = {
            @ApiResponse(responseCode = "204", description = "Bulletin deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Bulletin not found")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBulletin(
            @Parameter(description = "ID of the bulletin to delete", required = true) @PathVariable UUID id) { // Changed ID type to UUID
        if (bulletinService.deleteBulletin(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    @Operation(summary = "Get bulletins by priority", description = "Retrieve bulletins filtered by their priority (e.g., HIGH, MEDIUM, LOW, CRITICAL)", responses = {
            @ApiResponse(responseCode = "200", description = "List of bulletins by priority",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = BulletinDto.class))),
            @ApiResponse(responseCode = "400", description = "Invalid priority type")
    })
    @GetMapping("/by-priority/{priority}")
    public ResponseEntity<List<BulletinDto>> getBulletinsByPriority(
            @Parameter(description = "Priority of the bulletin (LOW, MEDIUM, HIGH, CRITICAL)", required = true) @PathVariable String priority) {
        try {
            BulletinPriority bulletinPriority = BulletinPriority.valueOf(priority.toUpperCase());
            List<BulletinDto> bulletins = bulletinService.getBulletinsByPriority(bulletinPriority);
            return ResponseEntity.ok(bulletins);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @Operation(summary = "Get bulletins by status", description = "Retrieve bulletins filtered by their status (e.g., ACTIVE, ARCHIVED, EXPIRED, DRAFT)", responses = {
            @ApiResponse(responseCode = "200", description = "List of bulletins by status",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = BulletinDto.class))),
            @ApiResponse(responseCode = "400", description = "Invalid status type")
    })
    @GetMapping("/by-status/{status}")
    public ResponseEntity<List<BulletinDto>> getBulletinsByStatus(
            @Parameter(description = "Status of the bulletin (ACTIVE, ARCHIVED, EXPIRED, DRAFT)", required = true) @PathVariable String status) {
        try {
            BulletinStatus bulletinStatus = BulletinStatus.valueOf(status.toUpperCase());
            List<BulletinDto> bulletins = bulletinService.getBulletinsByStatus(bulletinStatus);
            return ResponseEntity.ok(bulletins);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @Operation(summary = "Update bulletin status", responses = {
            @ApiResponse(responseCode = "200", description = "Bulletin status updated successfully"),
            @ApiResponse(responseCode = "404", description = "Bulletin not found"),
            @ApiResponse(responseCode = "400", description = "Invalid status type")
    })
    @PatchMapping("/{id}/status/{newStatus}")
    public ResponseEntity<Void> updateBulletinStatus(
            @Parameter(description = "ID of the bulletin to update", required = true) @PathVariable UUID id,
            @Parameter(description = "New status for the bulletin (ACTIVE, ARCHIVED, EXPIRED, DRAFT)", required = true) @PathVariable String newStatus) {
        try {
            BulletinStatus status = BulletinStatus.valueOf(newStatus.toUpperCase());
            if (bulletinService.updateBulletinStatus(id, status)) {
                return ResponseEntity.ok().build();
            }
            return ResponseEntity.notFound().build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }
}
