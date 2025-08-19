package com.noms.controller;

import com.noms.dto.BoatDto;
import com.noms.enums.BoatStatus;
import com.noms.service.BoatService;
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
@RequestMapping("/boats")
@Tag(name = "Boats Controller", description = "APIs for boat management")
@Validated
public class BoatController {

    private final BoatService boatService;

    public BoatController(BoatService boatService) {
        this.boatService = boatService;
    }

    // CREATE Operations
    @PostMapping
    @Operation(summary = "Create a new boat", description = "Creates a new boat in the system")
    public ResponseEntity<BoatDto> createBoat(@Valid @RequestBody BoatDto boatDto) {
        BoatDto createdBoat = boatService.createBoat(boatDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdBoat);
    }

    // READ Operations
    @GetMapping
    @Operation(summary = "Get all boats", description = "Retrieves all boats from the system")
    public ResponseEntity<List<BoatDto>> getAllBoats() {
        List<BoatDto> boats = boatService.getAllBoats();
        return ResponseEntity.ok(boats);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get boat by ID", description = "Retrieves a boat by its ID")
    public ResponseEntity<BoatDto> getBoatById(@Parameter(description = "Boat ID") @PathVariable UUID id) {
        Optional<BoatDto> boat = boatService.getBoatById(id);
        return boat.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/registration/{registrationNumber}")
    @Operation(summary = "Get boat by registration number", description = "Retrieves a boat by its registration number")
    public ResponseEntity<BoatDto> getBoatByRegistrationNumber(@Parameter(description = "Registration number") @PathVariable String registrationNumber) {
        Optional<BoatDto> boat = boatService.getBoatByRegistrationNumber(registrationNumber);
        return boat.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/owner/{ownerId}")
    @Operation(summary = "Get boats by owner ID", description = "Retrieves all boats for a specific owner")
    public ResponseEntity<List<BoatDto>> getBoatsByOwnerId(@Parameter(description = "Owner ID") @PathVariable UUID ownerId) {
        List<BoatDto> boats = boatService.getBoatsByOwnerId(ownerId);
        return ResponseEntity.ok(boats);
    }

    @GetMapping("/node/{nodeId}")
    @Operation(summary = "Get boats by node ID", description = "Retrieves all boats for a specific node")
    public ResponseEntity<List<BoatDto>> getBoatsByNodeId(@Parameter(description = "Node ID") @PathVariable UUID nodeId) {
        List<BoatDto> boats = boatService.getBoatsByNodeId(nodeId);
        return ResponseEntity.ok(boats);
    }

    @GetMapping("/status/{status}")
    @Operation(summary = "Get boats by status", description = "Retrieves all boats with a specific status")
    public ResponseEntity<List<BoatDto>> getBoatsByStatus(@Parameter(description = "Boat status") @PathVariable BoatStatus status) {
        List<BoatDto> boats = boatService.getBoatsByStatus(status);
        return ResponseEntity.ok(boats);
    }

    @GetMapping("/type/{boatType}")
    @Operation(summary = "Get boats by type", description = "Retrieves all boats of a specific type")
    public ResponseEntity<List<BoatDto>> getBoatsByType(@Parameter(description = "Boat type") @PathVariable String boatType) {
        List<BoatDto> boats = boatService.getBoatsByType(boatType);
        return ResponseEntity.ok(boats);
    }

    @GetMapping("/search")
    @Operation(summary = "Search boats by name", description = "Searches boats by name")
    public ResponseEntity<List<BoatDto>> searchBoatsByName(@Parameter(description = "Search term") @RequestParam String name) {
        List<BoatDto> boats = boatService.searchBoatsByName(name);
        return ResponseEntity.ok(boats);
    }

    @GetMapping("/manufacturer/{manufacturer}")
    @Operation(summary = "Get boats by manufacturer", description = "Retrieves all boats from a specific manufacturer")
    public ResponseEntity<List<BoatDto>> getBoatsByManufacturer(@Parameter(description = "Manufacturer") @PathVariable String manufacturer) {
        List<BoatDto> boats = boatService.getBoatsByManufacturer(manufacturer);
        return ResponseEntity.ok(boats);
    }

    @GetMapping("/year/{yearBuilt}")
    @Operation(summary = "Get boats by year built", description = "Retrieves all boats built in a specific year")
    public ResponseEntity<List<BoatDto>> getBoatsByYearBuilt(@Parameter(description = "Year built") @PathVariable Integer yearBuilt) {
        List<BoatDto> boats = boatService.getBoatsByYearBuilt(yearBuilt);
        return ResponseEntity.ok(boats);
    }

    // UPDATE Operations
    @PutMapping("/{id}")
    @Operation(summary = "Update boat", description = "Updates a boat completely")
    public ResponseEntity<BoatDto> updateBoat(@Parameter(description = "Boat ID") @PathVariable UUID id,
                                            @Valid @RequestBody BoatDto boatDto) {
        Optional<BoatDto> updatedBoat = boatService.updateBoat(id, boatDto);
        return updatedBoat.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}/status")
    @Operation(summary = "Update boat status", description = "Updates the status of a boat")
    public ResponseEntity<Void> updateBoatStatus(@Parameter(description = "Boat ID") @PathVariable UUID id,
                                                @Parameter(description = "New status") @RequestParam BoatStatus status) {
        boolean updated = boatService.updateBoatStatus(id, status);
        return updated ? ResponseEntity.ok().build() : ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}/transfer")
    @Operation(summary = "Transfer boat ownership", description = "Transfers ownership of a boat to a new owner")
    public ResponseEntity<Void> transferBoatOwnership(@Parameter(description = "Boat ID") @PathVariable UUID id,
                                                    @Parameter(description = "New owner ID") @RequestParam UUID newOwnerId) {
        boolean transferred = boatService.transferBoatOwnership(id, newOwnerId);
        return transferred ? ResponseEntity.ok().build() : ResponseEntity.notFound().build();
    }

    // DELETE Operations
    @DeleteMapping("/{id}")
    @Operation(summary = "Delete boat", description = "Deletes a boat from the system")
    public ResponseEntity<Void> deleteBoat(@Parameter(description = "Boat ID") @PathVariable UUID id) {
        boatService.deleteBoat(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/owner/{ownerId}")
    @Operation(summary = "Delete boats by owner", description = "Deletes all boats for a specific owner")
    public ResponseEntity<Void> deleteBoatsByOwnerId(@Parameter(description = "Owner ID") @PathVariable UUID ownerId) {
        boatService.deleteBoatsByOwnerId(ownerId);
        return ResponseEntity.noContent().build();
    }

    // UTILITY Operations
    @GetMapping("/count")
    @Operation(summary = "Get total boat count", description = "Returns the total number of boats")
    public ResponseEntity<Long> getTotalBoatCount() {
        long count = boatService.getTotalBoatCount();
        return ResponseEntity.ok(count);
    }

    @GetMapping("/count/status/{status}")
    @Operation(summary = "Get boat count by status", description = "Returns the number of boats with a specific status")
    public ResponseEntity<Long> getBoatCountByStatus(@Parameter(description = "Boat status") @PathVariable BoatStatus status) {
        long count = boatService.getBoatCountByStatus(status);
        return ResponseEntity.ok(count);
    }

    @GetMapping("/count/owner/{ownerId}")
    @Operation(summary = "Get boat count by owner", description = "Returns the number of boats for a specific owner")
    public ResponseEntity<Long> getBoatCountByOwnerId(@Parameter(description = "Owner ID") @PathVariable UUID ownerId) {
        long count = boatService.getBoatCountByOwnerId(ownerId);
        return ResponseEntity.ok(count);
    }

    @GetMapping("/exists/registration/{registrationNumber}")
    @Operation(summary = "Check if registration number exists", description = "Checks if a registration number already exists")
    public ResponseEntity<Boolean> existsByRegistrationNumber(@Parameter(description = "Registration number") @PathVariable String registrationNumber) {
        boolean exists = boatService.existsByRegistrationNumber(registrationNumber);
        return ResponseEntity.ok(exists);
    }
}
