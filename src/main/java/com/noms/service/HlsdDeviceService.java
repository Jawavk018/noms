package com.noms.service;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.noms.dto.HlsdDeviceDto;
import com.noms.entity.HlsdDevice;
import com.noms.enums.HlsdDeviceType;
import com.noms.repository.HlsdDeviceRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
public class HlsdDeviceService {

    private final HlsdDeviceRepository hlsdDeviceRepository;
    private final ModelMapper modelMapper;

    public HlsdDeviceService(HlsdDeviceRepository hlsdDeviceRepository, ModelMapper modelMapper) {
        this.hlsdDeviceRepository = hlsdDeviceRepository;
        this.modelMapper = modelMapper;
    }

    // CREATE
    public HlsdDeviceDto createHlsdDevice(HlsdDeviceDto hlsdDeviceDto) {
        HlsdDevice hlsdDevice = modelMapper.map(hlsdDeviceDto, HlsdDevice.class);
        hlsdDevice.setId(null);
        hlsdDevice.setCreatedAt(LocalDateTime.now());
        hlsdDevice.setUpdatedAt(LocalDateTime.now());
        hlsdDevice.setIsActive(true);
        HlsdDevice saved = hlsdDeviceRepository.save(hlsdDevice);
        return modelMapper.map(saved, HlsdDeviceDto.class);
    }

    // READ
    public List<HlsdDeviceDto> getAllHlsdDevices() {
        return hlsdDeviceRepository.findAll().stream()
                .map(hlsdDevice -> modelMapper.map(hlsdDevice, HlsdDeviceDto.class))
                .collect(Collectors.toList());
    }

    public Optional<HlsdDeviceDto> getHlsdDeviceById(UUID id) { // Changed ID type to UUID
        return hlsdDeviceRepository.findById(id).map(hlsdDevice -> modelMapper.map(hlsdDevice, HlsdDeviceDto.class));
    }

    public List<HlsdDeviceDto> getHlsdDevicesByNodeId(UUID nodeId) {
        return hlsdDeviceRepository.findByNodeId(nodeId).stream()
                .map(hlsdDevice -> modelMapper.map(hlsdDevice, HlsdDeviceDto.class))
                .collect(Collectors.toList());
    }

    public List<HlsdDeviceDto> getHlsdDevicesByType(HlsdDeviceType deviceType) {
        return hlsdDeviceRepository.findByDeviceType(deviceType).stream()
                .map(hlsdDevice -> modelMapper.map(hlsdDevice, HlsdDeviceDto.class))
                .collect(Collectors.toList());
    }

    public List<HlsdDeviceDto> getActiveHlsdDevices() {
        return hlsdDeviceRepository.findByIsActiveTrue().stream()
                .map(hlsdDevice -> modelMapper.map(hlsdDevice, HlsdDeviceDto.class))
                .collect(Collectors.toList());
    }

    public List<HlsdDeviceDto> getHlsdDevicesByBoatId(UUID boatId) { // Changed ID type to UUID
        return hlsdDeviceRepository.findByAssignedBoatId(boatId).stream()
                .map(hlsdDevice -> modelMapper.map(hlsdDevice, HlsdDeviceDto.class))
                .collect(Collectors.toList());
    }

    public List<HlsdDeviceDto> getHlsdDevicesByUserId(UUID userId) {
        return hlsdDeviceRepository.findByAssignedUserId(userId).stream()
                .map(hlsdDevice -> modelMapper.map(hlsdDevice, HlsdDeviceDto.class))
                .collect(Collectors.toList());
    }

    public Optional<HlsdDeviceDto> getHlsdDeviceByCode(String deviceCode) {
        return hlsdDeviceRepository.findByDeviceCode(deviceCode).map(hlsdDevice -> modelMapper.map(hlsdDevice, HlsdDeviceDto.class));
    }

    // UPDATE
    public Optional<HlsdDeviceDto> updateHlsdDevice(UUID id, HlsdDeviceDto hlsdDeviceDto) { // Changed ID type to UUID
        return hlsdDeviceRepository.findById(id)
                .map(existing -> {
                    existing.setNodeId(hlsdDeviceDto.getNodeId());
                    existing.setDeviceCode(hlsdDeviceDto.getDeviceCode());
                    existing.setDeviceType(hlsdDeviceDto.getDeviceType());
                    existing.setManufacturer(hlsdDeviceDto.getManufacturer());
                    existing.setModel(hlsdDeviceDto.getModel());
                    existing.setSerialNumber(hlsdDeviceDto.getSerialNumber());
                    existing.setFirmwareVersion(hlsdDeviceDto.getFirmwareVersion());
                    existing.setLastCommunication(hlsdDeviceDto.getLastCommunication());
                    existing.setBatteryLevel(hlsdDeviceDto.getBatteryLevel());
                    existing.setSignalStrength(hlsdDeviceDto.getSignalStrength());
                    existing.setIsActive(hlsdDeviceDto.getIsActive());
                    existing.setAssignedBoatId(hlsdDeviceDto.getAssignedBoatId());
                    existing.setAssignedUserId(hlsdDeviceDto.getAssignedUserId());
                    existing.setCalibrationDate(hlsdDeviceDto.getCalibrationDate());
                    existing.setNextCalibrationDate(hlsdDeviceDto.getNextCalibrationDate());
                    existing.setNotes(hlsdDeviceDto.getNotes());
                    existing.setUpdatedAt(LocalDateTime.now());
                    return modelMapper.map(hlsdDeviceRepository.save(existing), HlsdDeviceDto.class);
                });
    }

    public boolean activateHlsdDevice(UUID id) { // Changed ID type to UUID
        return hlsdDeviceRepository.findById(id)
                .map(device -> {
                    device.setIsActive(true);
                    device.setUpdatedAt(LocalDateTime.now());
                    hlsdDeviceRepository.save(device);
                    return true;
                }).orElse(false);
    }

    public boolean deactivateHlsdDevice(UUID id) { // Changed ID type to UUID
        return hlsdDeviceRepository.findById(id)
                .map(device -> {
                    device.setIsActive(false);
                    device.setUpdatedAt(LocalDateTime.now());
                    hlsdDeviceRepository.save(device);
                    return true;
                }).orElse(false);
    }

    public boolean calibrateHlsdDevice(UUID id, LocalDateTime calibrationDate, LocalDateTime nextCalibrationDate) { // Changed ID type to UUID
        return hlsdDeviceRepository.findById(id)
                .map(device -> {
                    device.setCalibrationDate(calibrationDate);
                    device.setNextCalibrationDate(nextCalibrationDate);
                    device.setUpdatedAt(LocalDateTime.now());
                    hlsdDeviceRepository.save(device);
                    return true;
                }).orElse(false);
    }

    public Optional<HlsdDeviceDto> assignHlsdDeviceToBoat(UUID deviceId, UUID boatId) { // Changed ID type to UUID
        return hlsdDeviceRepository.findById(deviceId)
                .map(device -> {
                    device.setAssignedBoatId(boatId);
                    device.setAssignedUserId(null); // Unassign from user if assigned to boat
                    device.setUpdatedAt(LocalDateTime.now());
                    return modelMapper.map(hlsdDeviceRepository.save(device), HlsdDeviceDto.class);
                });
    }

    public Optional<HlsdDeviceDto> assignHlsdDeviceToUser(UUID deviceId, UUID userId) { // Changed ID type to UUID
        return hlsdDeviceRepository.findById(deviceId)
                .map(device -> {
                    device.setAssignedUserId(userId);
                    device.setAssignedBoatId(null); // Unassign from boat if assigned to user
                    device.setUpdatedAt(LocalDateTime.now());
                    return modelMapper.map(hlsdDeviceRepository.save(device), HlsdDeviceDto.class);
                });
    }

    public Optional<HlsdDeviceDto> unassignHlsdDevice(UUID deviceId) { // Changed ID type to UUID
        return hlsdDeviceRepository.findById(deviceId)
                .map(device -> {
                    device.setAssignedBoatId(null);
                    device.setAssignedUserId(null);
                    device.setUpdatedAt(LocalDateTime.now());
                    return modelMapper.map(hlsdDeviceRepository.save(device), HlsdDeviceDto.class);
                });
    }

    // DELETE
    public boolean deleteHlsdDevice(UUID id) { // Changed ID type to UUID
        if (hlsdDeviceRepository.existsById(id)) {
            hlsdDeviceRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public void deleteHlsdDevicesByNodeId(UUID nodeId) {
        hlsdDeviceRepository.deleteByNodeId(nodeId);
    }

    // UTILITY
    public long getTotalHlsdDeviceCount() {
        return hlsdDeviceRepository.count();
    }

    public long getActiveHlsdDeviceCount() {
        return hlsdDeviceRepository.countByIsActiveTrue();
    }

    public List<HlsdDeviceDto> getHlsdDevicesNeedingCalibration() {
        return hlsdDeviceRepository.findByNextCalibrationDateBefore(LocalDateTime.now()).stream()
                .map(hlsdDevice -> modelMapper.map(hlsdDevice, HlsdDeviceDto.class))
                .collect(Collectors.toList());
    }
}
