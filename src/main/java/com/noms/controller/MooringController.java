package com.noms.controller;

import com.noms.dto.MooringDto;
import com.noms.enums.MooringType;
import com.noms.service.MooringService;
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
@RequestMapping("/api/v1/moorings")
@Tag(name = "Mooring Management", description = "API for managing mooring points")
public class MooringController {

    private final MooringService mooringService;

    public MooringController(MooringService mooringService) {
        this.mooringService = mooringService;
    }

    @Operation(summary = "Get all moorings", responses = {
            @ApiResponse(responseCode = "200", description = "List of all mooring points",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = MooringDto.class)))
    })
    @GetMapping
    public ResponseEntity<List<MooringDto>> getAllMoorings() {
        List<MooringDto> moorings = mooringService.getAllMoorings();
        return ResponseEntity.ok(moorings);
    }

    @Operation(summary = "Get mooring by ID", responses = {
            @ApiResponse(responseCode = "200", description = "Mooring found",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = MooringDto.class))),
            @ApiResponse(responseCode = "404", description = "Mooring not found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<MooringDto> getMooringById(
            @Parameter(description = "ID of the mooring to retrieve", required = true) @PathVariable UUID id) { // Changed ID type to UUID
        return mooringService.getMooringById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Operation(summary = "Create a new mooring", responses = {
            @ApiResponse(responseCode = "201", description = "Mooring created successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = MooringDto.class))),
            @ApiResponse(responseCode = "400", description = "Invalid input")
    })
    @PostMapping
    public ResponseEntity<MooringDto> createMooring(@Valid @RequestBody MooringDto mooringDto) {
        MooringDto createdMooring = mooringService.createMooring(mooringDto);
        return new ResponseEntity<>(createdMooring, HttpStatus.CREATED);
    }

    @Operation(summary = "Update an existing mooring", responses = {
            @ApiResponse(responseCode = "200", description = "Mooring updated successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = MooringDto.class))),
            @ApiResponse(responseCode = "404", description = "Mooring not found"),
            @ApiResponse(responseCode = "400", description = "Invalid input")
    })
    @PutMapping("/{id}")
    public ResponseEntity<MooringDto> updateMooring(
            @Parameter(description = "ID of the mooring to update", required = true) @PathVariable UUID id, // Changed ID type to UUID
            @Valid @RequestBody MooringDto mooringDto) {
        return mooringService.updateMooring(id, mooringDto)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Operation(summary = "Delete a mooring", responses = {
            @ApiResponse(responseCode = "204", description = "Mooring deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Mooring not found")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMooring(
            @Parameter(description = "ID of the mooring to delete", required = true) @PathVariable UUID id) { // Changed ID type to UUID
        if (mooringService.deleteMooring(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    @Operation(summary = "Get moorings by type", description = "Retrieve a list of mooring points filtered by their type", responses = {
            @ApiResponse(responseCode = "200", description = "List of moorings by type",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = MooringDto.class))),
            @ApiResponse(responseCode = "400", description = "Invalid mooring type")
    })
    @GetMapping("/by-type/{type}")
    public ResponseEntity<List<MooringDto>> getMooringsByType(
            @Parameter(description = "Type of the mooring (TEMPORARY, PERMANENT, VISITOR, MAINTENANCE)", required = true) @PathVariable String type) {
        try {
            MooringType mooringType = MooringType.valueOf(type.toUpperCase());
            List<MooringDto> moorings = mooringService.getMooringsByType(mooringType);
            return ResponseEntity.ok(moorings);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @Operation(summary = "Assign boat to mooring", responses = {
            @ApiResponse(responseCode = "200", description = "Boat assigned to mooring successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = MooringDto.class))),
            @ApiResponse(responseCode = "404", description = "Mooring or boat not found")
    })
    @PutMapping("/{mooringId}/assign/{boatId}")
    public ResponseEntity<MooringDto> assignBoatToMooring(
            @Parameter(description = "ID of the mooring", required = true) @PathVariable UUID mooringId, // Changed ID type to UUID
            @Parameter(description = "ID of the boat to assign", required = true) @PathVariable UUID boatId) { // Changed ID type to UUID
        return mooringService.assignBoatToMooring(mooringId, boatId)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Operation(summary = "Unassign boat from mooring", responses = {
            @ApiResponse(responseCode = "200", description = "Boat unassigned from mooring successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = MooringDto.class))),
            @ApiResponse(responseCode = "404", description = "Mooring not found")
    })
    @PutMapping("/{mooringId}/unassign")
    public ResponseEntity<MooringDto> unassignBoatFromMooring(
            @Parameter(description = "ID of the mooring", required = true) @PathVariable UUID mooringId) { // Changed ID type to UUID
        return mooringService.unassignBoatFromMooring(mooringId)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
