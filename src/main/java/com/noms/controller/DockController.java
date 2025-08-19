package com.noms.controller;

import com.noms.dto.DockDto;
import com.noms.enums.DockType;
import com.noms.service.DockService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/docks")
@Tag(name = "Docks Controller", description = "APIs for dock management")
@Validated
public class DockController {

    private final DockService dockService;

    public DockController(DockService dockService) {
        this.dockService = dockService;
    }

    // CREATE Operations
    @PostMapping
    @Operation(summary = "Create a new dock", description = "Creates a new dock in the system")
    public ResponseEntity<DockDto> createDock(@Valid @RequestBody DockDto dockDto) {
        DockDto createdDock = dockService.createDock(dockDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdDock);
    }

    // READ Operations
    @GetMapping
    @Operation(summary = "Get all docks", description = "Retrieves all docks from the system")
    public ResponseEntity<List<DockDto>> getAllDocks() {
        List<DockDto> docks = dockService.getAllDocks();
        return ResponseEntity.ok(docks);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get dock by ID", description = "Retrieves a dock by its ID")
    public ResponseEntity<DockDto> getDockById(@Parameter(description = "Dock ID") @PathVariable UUID id) {
        Optional<DockDto> dock = dockService.getDockById(id);
        return dock.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/node/{nodeId}")
    @Operation(summary = "Get docks by node ID", description = "Retrieves all docks for a specific node")
    public ResponseEntity<List<DockDto>> getDocksByNodeId(@Parameter(description = "Node ID") @PathVariable UUID nodeId) {
        List<DockDto> docks = dockService.getDocksByNodeId(nodeId);
        return ResponseEntity.ok(docks);
    }

    @GetMapping("/type/{dockType}")
    @Operation(summary = "Get docks by type", description = "Retrieves all docks of a specific type")
    public ResponseEntity<List<DockDto>> getDocksByType(@Parameter(description = "Dock type") @PathVariable DockType dockType) {
        List<DockDto> docks = dockService.getDocksByType(dockType);
        return ResponseEntity.ok(docks);
    }

    @GetMapping("/available")
    @Operation(summary = "Get available docks", description = "Retrieves all available docks")
    public ResponseEntity<List<DockDto>> getAvailableDocks() {
        List<DockDto> docks = dockService.getAvailableDocks();
        return ResponseEntity.ok(docks);
    }

    @GetMapping("/occupied")
    @Operation(summary = "Get occupied docks", description = "Retrieves all occupied docks")
    public ResponseEntity<List<DockDto>> getOccupiedDocks() {
        List<DockDto> docks = dockService.getOccupiedDocks();
        return ResponseEntity.ok(docks);
    }

    @GetMapping("/operational")
    @Operation(summary = "Get operational docks", description = "Retrieves all operational docks")
    public ResponseEntity<List<DockDto>> getOperationalDocks() {
        List<DockDto> docks = dockService.getOperationalDocks();
        return ResponseEntity.ok(docks);
    }

    @GetMapping("/price-range")
    @Operation(summary = "Get docks by price range", description = "Retrieves docks within a price range")
    public ResponseEntity<List<DockDto>> getDocksByPriceRange(
            @Parameter(description = "Minimum price") @RequestParam BigDecimal minPrice,
            @Parameter(description = "Maximum price") @RequestParam BigDecimal maxPrice) {
        List<DockDto> docks = dockService.getDocksByPriceRange(minPrice, maxPrice);
        return ResponseEntity.ok(docks);
    }

    @GetMapping("/node/{nodeId}/number/{dockNumber}")
    @Operation(summary = "Get dock by node and dock number", description = "Retrieves a dock by node ID and dock number")
    public ResponseEntity<DockDto> getDockByNodeIdAndDockNumber(
            @Parameter(description = "Node ID") @PathVariable UUID nodeId,
            @Parameter(description = "Dock number") @PathVariable String dockNumber) {
        Optional<DockDto> dock = dockService.getDockByNodeIdAndDockNumber(nodeId, dockNumber);
        return dock.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // UPDATE Operations
    @PutMapping("/{id}")
    @Operation(summary = "Update dock", description = "Updates a dock completely")
    public ResponseEntity<DockDto> updateDock(@Parameter(description = "Dock ID") @PathVariable UUID id,
                                            @Valid @RequestBody DockDto dockDto) {
        Optional<DockDto> updatedDock = dockService.updateDock(id, dockDto);
        return updatedDock.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}/occupy")
    @Operation(summary = "Occupy dock", description = "Marks a dock as occupied")
    public ResponseEntity<Void> occupyDock(@Parameter(description = "Dock ID") @PathVariable UUID id) {
        boolean occupied = dockService.occupyDock(id);
        return occupied ? ResponseEntity.ok().build() : ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}/vacate")
    @Operation(summary = "Vacate dock", description = "Marks a dock as available")
    public ResponseEntity<Void> vacateDock(@Parameter(description = "Dock ID") @PathVariable UUID id) {
        boolean vacated = dockService.vacateDock(id);
        return vacated ? ResponseEntity.ok().build() : ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}/operational")
    @Operation(summary = "Set dock operational status", description = "Sets the operational status of a dock")
    public ResponseEntity<Void> setDockOperational(@Parameter(description = "Dock ID") @PathVariable UUID id,
                                                  @Parameter(description = "Operational status") @RequestParam boolean operational) {
        boolean updated = dockService.setDockOperational(id, operational);
        return updated ? ResponseEntity.ok().build() : ResponseEntity.notFound().build();
    }

    // DELETE Operations
    @DeleteMapping("/{id}")
    @Operation(summary = "Delete dock", description = "Deletes a dock from the system")
    public ResponseEntity<Void> deleteDock(@Parameter(description = "Dock ID") @PathVariable UUID id) {
        dockService.deleteDock(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/node/{nodeId}")
    @Operation(summary = "Delete docks by node", description = "Deletes all docks for a specific node")
    public ResponseEntity<Void> deleteDocksByNodeId(@Parameter(description = "Node ID") @PathVariable UUID nodeId) {
        dockService.deleteDocksByNodeId(nodeId);
        return ResponseEntity.noContent().build();
    }

    // UTILITY Operations
    @GetMapping("/count")
    @Operation(summary = "Get total dock count", description = "Returns the total number of docks")
    public ResponseEntity<Long> getTotalDockCount() {
        long count = dockService.getTotalDockCount();
        return ResponseEntity.ok(count);
    }

    @GetMapping("/count/available")
    @Operation(summary = "Get available dock count", description = "Returns the number of available docks")
    public ResponseEntity<Long> getAvailableDockCount() {
        long count = dockService.getAvailableDockCount();
        return ResponseEntity.ok(count);
    }

    @GetMapping("/count/occupied")
    @Operation(summary = "Get occupied dock count", description = "Returns the number of occupied docks")
    public ResponseEntity<Long> getOccupiedDockCount() {
        long count = dockService.getOccupiedDockCount();
        return ResponseEntity.ok(count);
    }

    @GetMapping("/{id}/available")
    @Operation(summary = "Check if dock is available", description = "Checks if a dock is available")
    public ResponseEntity<Boolean> isDockAvailable(@Parameter(description = "Dock ID") @PathVariable UUID id) {
        boolean available = dockService.isDockAvailable(id);
        return ResponseEntity.ok(available);
    }
}
