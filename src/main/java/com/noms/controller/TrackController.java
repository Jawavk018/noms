package com.noms.controller;

import com.noms.dto.TrackDto;
import com.noms.service.TrackService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/tracks")
@Tag(name = "Tracks Controller", description = "APIs for track management")
@Validated
public class TrackController {

    private final TrackService trackService;

    public TrackController(TrackService trackService) {
        this.trackService = trackService;
    }

    // CREATE Operations
    @PostMapping
    @Operation(summary = "Create a new track", description = "Creates a new track record in the system")
    public ResponseEntity<TrackDto> createTrack(@Valid @RequestBody TrackDto trackDto) {
        TrackDto createdTrack = trackService.createTrack(trackDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdTrack);
    }

    @PostMapping("/batch")
    @Operation(summary = "Create multiple tracks", description = "Creates multiple track records in batch")
    public ResponseEntity<List<TrackDto>> createTracks(@Valid @RequestBody List<TrackDto> trackDtos) {
        List<TrackDto> createdTracks = trackService.createTracks(trackDtos);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdTracks);
    }

    // READ Operations
    @GetMapping
    @Operation(summary = "Get all tracks", description = "Retrieves all tracks from the system")
    public ResponseEntity<List<TrackDto>> getAllTracks() {
        List<TrackDto> tracks = trackService.getAllTracks();
        return ResponseEntity.ok(tracks);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get track by ID", description = "Retrieves a track by its ID")
    public ResponseEntity<TrackDto> getTrackById(@Parameter(description = "Track ID") @PathVariable UUID id) {
        Optional<TrackDto> track = trackService.getTrackById(id);
        return track.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/boat/{boatId}")
    @Operation(summary = "Get tracks by boat ID", description = "Retrieves all tracks for a specific boat")
    public ResponseEntity<List<TrackDto>> getTracksByBoatId(@Parameter(description = "Boat ID") @PathVariable UUID boatId) {
        List<TrackDto> tracks = trackService.getTracksByBoatId(boatId);
        return ResponseEntity.ok(tracks);
    }

    @GetMapping("/node/{nodeId}")
    @Operation(summary = "Get tracks by node ID", description = "Retrieves all tracks for a specific node")
    public ResponseEntity<List<TrackDto>> getTracksByNodeId(@Parameter(description = "Node ID") @PathVariable UUID nodeId) {
        List<TrackDto> tracks = trackService.getTracksByNodeId(nodeId);
        return ResponseEntity.ok(tracks);
    }

    @GetMapping("/boat/{boatId}/time-range")
    @Operation(summary = "Get tracks by boat and time range", description = "Retrieves tracks for a boat within a time range")
    public ResponseEntity<List<TrackDto>> getTracksByBoatIdAndTimeRange(
            @Parameter(description = "Boat ID") @PathVariable UUID boatId,
            @Parameter(description = "Start time") @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startTime,
            @Parameter(description = "End time") @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endTime) {
        List<TrackDto> tracks = trackService.getTracksByBoatIdAndTimeRange(boatId, startTime, endTime);
        return ResponseEntity.ok(tracks);
    }

    @GetMapping("/boat/{boatId}/recent")
    @Operation(summary = "Get recent tracks by boat", description = "Retrieves recent tracks for a specific boat")
    public ResponseEntity<List<TrackDto>> getRecentTracksByBoatId(
            @Parameter(description = "Boat ID") @PathVariable UUID boatId,
            @Parameter(description = "Limit") @RequestParam(defaultValue = "10") int limit) {
        List<TrackDto> tracks = trackService.getRecentTracksByBoatId(boatId, limit);
        return ResponseEntity.ok(tracks);
    }

    @GetMapping("/boat/{boatId}/latest")
    @Operation(summary = "Get latest track by boat", description = "Retrieves the latest track for a specific boat")
    public ResponseEntity<TrackDto> getLatestTrackByBoatId(@Parameter(description = "Boat ID") @PathVariable UUID boatId) {
        Optional<TrackDto> track = trackService.getLatestTrackByBoatId(boatId);
        return track.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/location-range")
    @Operation(summary = "Get tracks by location range", description = "Retrieves tracks within a geographic area")
    public ResponseEntity<List<TrackDto>> getTracksByLocationRange(
            @Parameter(description = "Minimum latitude") @RequestParam BigDecimal minLat,
            @Parameter(description = "Maximum latitude") @RequestParam BigDecimal maxLat,
            @Parameter(description = "Minimum longitude") @RequestParam BigDecimal minLng,
            @Parameter(description = "Maximum longitude") @RequestParam BigDecimal maxLng) {
        List<TrackDto> tracks = trackService.getTracksByLocationRange(minLat, maxLat, minLng, maxLng);
        return ResponseEntity.ok(tracks);
    }

    // UPDATE Operations
    @PutMapping("/{id}")
    @Operation(summary = "Update track", description = "Updates a track completely")
    public ResponseEntity<TrackDto> updateTrack(@Parameter(description = "Track ID") @PathVariable UUID id,
                                              @Valid @RequestBody TrackDto trackDto) {
        Optional<TrackDto> updatedTrack = trackService.updateTrack(id, trackDto);
        return updatedTrack.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE Operations
    @DeleteMapping("/{id}")
    @Operation(summary = "Delete track", description = "Deletes a track from the system")
    public ResponseEntity<Void> deleteTrack(@Parameter(description = "Track ID") @PathVariable UUID id) {
        trackService.deleteTrack(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/boat/{boatId}")
    @Operation(summary = "Delete tracks by boat", description = "Deletes all tracks for a specific boat")
    public ResponseEntity<Void> deleteTracksByBoatId(@Parameter(description = "Boat ID") @PathVariable UUID boatId) {
        trackService.deleteTracksByBoatId(boatId);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/old")
    @Operation(summary = "Delete old tracks", description = "Deletes tracks older than a specific date")
    public ResponseEntity<Void> deleteOldTracks(
            @Parameter(description = "Before date") @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime beforeDate) {
        trackService.deleteOldTracks(beforeDate);
        return ResponseEntity.noContent().build();
    }

    // UTILITY Operations
    @GetMapping("/count")
    @Operation(summary = "Get total track count", description = "Returns the total number of tracks")
    public ResponseEntity<Long> getTotalTrackCount() {
        long count = trackService.getTotalTrackCount();
        return ResponseEntity.ok(count);
    }

    @GetMapping("/count/boat/{boatId}")
    @Operation(summary = "Get track count by boat", description = "Returns the number of tracks for a specific boat")
    public ResponseEntity<Long> getTrackCountByBoatId(@Parameter(description = "Boat ID") @PathVariable UUID boatId) {
        long count = trackService.getTrackCountByBoatId(boatId);
        return ResponseEntity.ok(count);
    }
}
