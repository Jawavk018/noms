package com.noms.service;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.noms.dto.SensorDto;
import com.noms.entity.Sensor;
import com.noms.enums.SensorType;
import com.noms.repository.SensorRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
public class SensorService {

    private final SensorRepository sensorRepository;
    private final ModelMapper modelMapper;

    public SensorService(SensorRepository sensorRepository, ModelMapper modelMapper) {
        this.sensorRepository = sensorRepository;
        this.modelMapper = modelMapper;
    }

    // CREATE
    public SensorDto createSensor(SensorDto sensorDto) {
        Sensor sensor = convertToEntity(sensorDto);
        sensor.setId(null);
        sensor.setCreatedAt(LocalDateTime.now());
        sensor.setUpdatedAt(LocalDateTime.now());
        sensor.setIsActive(true);
        Sensor saved = sensorRepository.save(sensor);
        return convertToDto(saved);
    }

    // READ
    public List<SensorDto> getAllSensors() {
        return sensorRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public Optional<SensorDto> getSensorById(UUID id) {
        return sensorRepository.findById(id).map(this::convertToDto);
    }

    public List<SensorDto> getSensorsByNodeId(UUID nodeId) {
        return sensorRepository.findByNodeId(nodeId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public List<SensorDto> getSensorsByType(SensorType sensorType) {
        return sensorRepository.findBySensorType(sensorType).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public List<SensorDto> getActiveSensors() {
        return sensorRepository.findByIsActiveTrue().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public List<SensorDto> getSensorsByDockId(UUID dockId) {
        return sensorRepository.findByDockId(dockId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public List<SensorDto> getSensorsByMooringId(UUID mooringId) {
        return sensorRepository.findByMooringId(mooringId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public Optional<SensorDto> getSensorByNodeIdAndSensorCode(UUID nodeId, String sensorCode) {
        return sensorRepository.findByNodeIdAndSensorCode(nodeId, sensorCode).map(this::convertToDto);
    }

    // UPDATE
    public Optional<SensorDto> updateSensor(UUID id, SensorDto sensorDto) {
        return sensorRepository.findById(id)
                .map(existing -> {
                    existing.setNodeId(sensorDto.getNodeId());
                    existing.setSensorCode(sensorDto.getSensorCode());
                    existing.setSensorType(sensorDto.getSensorType());
                    existing.setLocationDescription(sensorDto.getLocationDescription());
                    existing.setLocationLat(sensorDto.getLocationLat());
                    existing.setLocationLng(sensorDto.getLocationLng());
                    existing.setDockId(sensorDto.getDockId());
                    existing.setMooringId(sensorDto.getMooringId());
                    existing.setIsActive(sensorDto.getIsActive());
                    existing.setCalibrationDate(sensorDto.getCalibrationDate());
                    existing.setNextCalibrationDate(sensorDto.getNextCalibrationDate());
                    existing.setMinThreshold(sensorDto.getMinThreshold());
                    existing.setMaxThreshold(sensorDto.getMaxThreshold());
                    existing.setUnit(sensorDto.getUnit());
                    existing.setUpdatedAt(LocalDateTime.now());
                    return convertToDto(sensorRepository.save(existing));
                });
    }

    public boolean activateSensor(UUID id) {
        return sensorRepository.findById(id)
                .map(sensor -> {
                    sensor.setIsActive(true);
                    sensor.setUpdatedAt(LocalDateTime.now());
                    sensorRepository.save(sensor);
                    return true;
                }).orElse(false);
    }

    public boolean deactivateSensor(UUID id) {
        return sensorRepository.findById(id)
                .map(sensor -> {
                    sensor.setIsActive(false);
                    sensor.setUpdatedAt(LocalDateTime.now());
                    sensorRepository.save(sensor);
                    return true;
                }).orElse(false);
    }

    public boolean calibrateSensor(UUID id, LocalDateTime calibrationDate, LocalDateTime nextCalibrationDate) {
        return sensorRepository.findById(id)
                .map(sensor -> {
                    sensor.setCalibrationDate(calibrationDate);
                    sensor.setNextCalibrationDate(nextCalibrationDate);
                    sensor.setUpdatedAt(LocalDateTime.now());
                    sensorRepository.save(sensor);
                    return true;
                }).orElse(false);
    }

    // DELETE
    public void deleteSensor(UUID id) {
        sensorRepository.deleteById(id);
    }

    public void deleteSensorsByNodeId(UUID nodeId) {
        sensorRepository.deleteByNodeId(nodeId);
    }

    // UTILITY
    public long getTotalSensorCount() {
        return sensorRepository.count();
    }

    public long getActiveSensorCount() {
        return sensorRepository.countByIsActiveTrue();
    }

    public List<SensorDto> getSensorsNeedingCalibration() {
        return sensorRepository.findByNextCalibrationDateBefore(LocalDateTime.now()).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    private SensorDto convertToDto(Sensor sensor) {
        return modelMapper.map(sensor, SensorDto.class);
    }

    private Sensor convertToEntity(SensorDto sensorDto) {
        return modelMapper.map(sensorDto, Sensor.class);
    }
}
