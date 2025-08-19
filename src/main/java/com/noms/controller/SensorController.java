package com.noms.controller;

import com.noms.dto.SensorDto;
import com.noms.enums.SensorType;
import com.noms.service.SensorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/sensors")
@Tag(name = "Sensors Controller", description = "APIs for sensor management")
@Validated
public class SensorController {

    private final SensorService sensorService;

    public SensorController(SensorService sensorService) {
        this.sensorService = sensorService;
    }

    // CREATE Operations
    @PostMapping
    @Operation(summary = "Create a new sensor", description = "Creates a new sensor in the system")
    public ResponseEntity<SensorDto> createSensor(@Valid @RequestBody SensorDto sensorDto) {
        SensorDto createdSensor = sensorService.createSensor(sensorDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdSensor);
    }

    // READ Operations
    @GetMapping
    @Operation(summary = "Get all sensors", description = "Retrieves all sensors from the system")
    public ResponseEntity<List<SensorDto>> getAllSensors() {
        List<SensorDto> sensors = sensorService.getAllSensors();
        return ResponseEntity.ok(sensors);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get sensor by ID", description = "Retrieves a sensor by its ID")
    public ResponseEntity<SensorDto> getSensorById(@Parameter(description = "Sensor ID") @PathVariable UUID id) {
        Optional<SensorDto> sensor = sensorService.getSensorById(id);
        return sensor.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/node/{nodeId}")
    @Operation(summary = "Get sensors by node ID", description = "Retrieves all sensors for a specific node")
    public ResponseEntity<List<SensorDto>> getSensorsByNodeId(@Parameter(description = "Node ID") @PathVariable UUID nodeId) {
        List<SensorDto> sensors = sensorService.getSensorsByNodeId(nodeId);
        return ResponseEntity.ok(sensors);
    }

    @GetMapping("/type/{sensorType}")
    @Operation(summary = "Get sensors by type", description = "Retrieves all sensors of a specific type")
    public ResponseEntity<List<SensorDto>> getSensorsByType(@Parameter(description = "Sensor type") @PathVariable SensorType sensorType) {
        List<SensorDto> sensors = sensorService.getSensorsByType(sensorType);
        return ResponseEntity.ok(sensors);
    }

    @GetMapping("/active")
    @Operation(summary = "Get active sensors", description = "Retrieves all active sensors")
    public ResponseEntity<List<SensorDto>> getActiveSensors() {
        List<SensorDto> sensors = sensorService.getActiveSensors();
        return ResponseEntity.ok(sensors);
    }

    @GetMapping("/dock/{dockId}")
    @Operation(summary = "Get sensors by dock ID", description = "Retrieves all sensors for a specific dock")
    public ResponseEntity<List<SensorDto>> getSensorsByDockId(@Parameter(description = "Dock ID") @PathVariable UUID dockId) {
        List<SensorDto> sensors = sensorService.getSensorsByDockId(dockId);
        return ResponseEntity.ok(sensors);
    }

    @GetMapping("/mooring/{mooringId}")
    @Operation(summary = "Get sensors by mooring ID", description = "Retrieves all sensors for a specific mooring")
    public ResponseEntity<List<SensorDto>> getSensorsByMooringId(@Parameter(description = "Mooring ID") @PathVariable UUID mooringId) {
        List<SensorDto> sensors = sensorService.getSensorsByMooringId(mooringId);
        return ResponseEntity.ok(sensors);
    }

    @GetMapping("/node/{nodeId}/code/{sensorCode}")
    @Operation(summary = "Get sensor by node and code", description = "Retrieves a sensor by node ID and sensor code")
    public ResponseEntity<SensorDto> getSensorByNodeIdAndSensorCode(
            @Parameter(description = "Node ID") @PathVariable UUID nodeId,
            @Parameter(description = "Sensor code") @PathVariable String sensorCode) {
        Optional<SensorDto> sensor = sensorService.getSensorByNodeIdAndSensorCode(nodeId, sensorCode);
        return sensor.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/calibration-needed")
    @Operation(summary = "Get sensors needing calibration", description = "Retrieves sensors that need calibration")
    public ResponseEntity<List<SensorDto>> getSensorsNeedingCalibration() {
        List<SensorDto> sensors = sensorService.getSensorsNeedingCalibration();
        return ResponseEntity.ok(sensors);
    }

    // UPDATE Operations
    @PutMapping("/{id}")
    @Operation(summary = "Update sensor", description = "Updates a sensor completely")
    public ResponseEntity<SensorDto> updateSensor(@Parameter(description = "Sensor ID") @PathVariable UUID id,
                                                @Valid @RequestBody SensorDto sensorDto) {
        Optional<SensorDto> updatedSensor = sensorService.updateSensor(id, sensorDto);
        return updatedSensor.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}/activate")
    @Operation(summary = "Activate sensor", description = "Activates a sensor")
    public ResponseEntity<Void> activateSensor(@Parameter(description = "Sensor ID") @PathVariable UUID id) {
        boolean activated = sensorService.activateSensor(id);
        return activated ? ResponseEntity.ok().build() : ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}/deactivate")
    @Operation(summary = "Deactivate sensor", description = "Deactivates a sensor")
    public ResponseEntity<Void> deactivateSensor(@Parameter(description = "Sensor ID") @PathVariable UUID id) {
        boolean deactivated = sensorService.deactivateSensor(id);
        return deactivated ? ResponseEntity.ok().build() : ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}/calibrate")
    @Operation(summary = "Calibrate sensor", description = "Updates sensor calibration dates")
    public ResponseEntity<Void> calibrateSensor(
            @Parameter(description = "Sensor ID") @PathVariable UUID id,
            @Parameter(description = "Calibration date") @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime calibrationDate,
            @Parameter(description = "Next calibration date") @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime nextCalibrationDate) {
        boolean calibrated = sensorService.calibrateSensor(id, calibrationDate, nextCalibrationDate);
        return calibrated ? ResponseEntity.ok().build() : ResponseEntity.notFound().build();
    }

    // DELETE Operations
    @DeleteMapping("/{id}")
    @Operation(summary = "Delete sensor", description = "Deletes a sensor from the system")
    public ResponseEntity<Void> deleteSensor(@Parameter(description = "Sensor ID") @PathVariable UUID id) {
        sensorService.deleteSensor(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/node/{nodeId}")
    @Operation(summary = "Delete sensors by node", description = "Deletes all sensors for a specific node")
    public ResponseEntity<Void> deleteSensorsByNodeId(@Parameter(description = "Node ID") @PathVariable UUID nodeId) {
        sensorService.deleteSensorsByNodeId(nodeId);
        return ResponseEntity.noContent().build();
    }

    // UTILITY Operations
    @GetMapping("/count")
    @Operation(summary = "Get total sensor count", description = "Returns the total number of sensors")
    public ResponseEntity<Long> getTotalSensorCount() {
        long count = sensorService.getTotalSensorCount();
        return ResponseEntity.ok(count);
    }

    @GetMapping("/count/active")
    @Operation(summary = "Get active sensor count", description = "Returns the number of active sensors")
    public ResponseEntity<Long> getActiveSensorCount() {
        long count = sensorService.getActiveSensorCount();
        return ResponseEntity.ok(count);
    }
}
