package com.noms.service;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.noms.dto.DockDto;
import com.noms.entity.Dock;
import com.noms.enums.DockType;
import com.noms.repository.DockRepository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
public class DockService {

    private final DockRepository dockRepository;
    private final ModelMapper modelMapper;

    public DockService(DockRepository dockRepository, ModelMapper modelMapper) {
        this.dockRepository = dockRepository;
        this.modelMapper = modelMapper;
    }

    // CREATE
    public DockDto createDock(DockDto dockDto) {
        Dock dock = convertToEntity(dockDto);
        dock.setId(null);
        dock.setCreatedAt(LocalDateTime.now());
        dock.setUpdatedAt(LocalDateTime.now());
        dock.setIsOccupied(false);
        dock.setIsOperational(true);
        Dock saved = dockRepository.save(dock);
        return convertToDto(saved);
    }

    // READ
    public List<DockDto> getAllDocks() {
        return dockRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public Optional<DockDto> getDockById(UUID id) {
        return dockRepository.findById(id).map(this::convertToDto);
    }

    public List<DockDto> getDocksByNodeId(UUID nodeId) {
        return dockRepository.findByNodeId(nodeId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public List<DockDto> getDocksByType(DockType dockType) {
        return dockRepository.findByDockType(dockType).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public List<DockDto> getAvailableDocks() {
        return dockRepository.findByIsOccupiedFalseAndIsOperationalTrue().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public List<DockDto> getOccupiedDocks() {
        return dockRepository.findByIsOccupiedTrue().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public List<DockDto> getOperationalDocks() {
        return dockRepository.findByIsOperationalTrue().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public List<DockDto> getDocksByPriceRange(BigDecimal minPrice, BigDecimal maxPrice) {
        return dockRepository.findByDailyRateBetween(minPrice, maxPrice).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public Optional<DockDto> getDockByNodeIdAndDockNumber(UUID nodeId, String dockNumber) {
        return dockRepository.findByNodeIdAndDockNumber(nodeId, dockNumber).map(this::convertToDto);
    }

    // UPDATE
    public Optional<DockDto> updateDock(UUID id, DockDto dockDto) {
        return dockRepository.findById(id)
                .map(existing -> {
                    existing.setNodeId(dockDto.getNodeId());
                    existing.setName(dockDto.getName());
                    existing.setDockNumber(dockDto.getDockNumber());
                    existing.setDockType(dockDto.getDockType());
                    existing.setLengthMeters(dockDto.getLengthMeters());
                    existing.setWidthMeters(dockDto.getWidthMeters());
                    existing.setMaxBoatLength(dockDto.getMaxBoatLength());
                    existing.setMaxBoatWidth(dockDto.getMaxBoatWidth());
                    existing.setDepthMeters(dockDto.getDepthMeters());
                    existing.setUtilities(dockDto.getUtilities());
                    existing.setLocationLat(dockDto.getLocationLat());
                    existing.setLocationLng(dockDto.getLocationLng());
                    existing.setIsOccupied(dockDto.getIsOccupied());
                    existing.setIsOperational(dockDto.getIsOperational());
                    existing.setDailyRate(dockDto.getDailyRate());
                    existing.setMonthlyRate(dockDto.getMonthlyRate());
                    existing.setUpdatedAt(LocalDateTime.now());
                    return convertToDto(dockRepository.save(existing));
                });
    }

    public boolean occupyDock(UUID id) {
        return dockRepository.findById(id)
                .map(dock -> {
                    dock.setIsOccupied(true);
                    dock.setUpdatedAt(LocalDateTime.now());
                    dockRepository.save(dock);
                    return true;
                }).orElse(false);
    }

    public boolean vacateDock(UUID id) {
        return dockRepository.findById(id)
                .map(dock -> {
                    dock.setIsOccupied(false);
                    dock.setUpdatedAt(LocalDateTime.now());
                    dockRepository.save(dock);
                    return true;
                }).orElse(false);
    }

    public boolean setDockOperational(UUID id, boolean operational) {
        return dockRepository.findById(id)
                .map(dock -> {
                    dock.setIsOperational(operational);
                    dock.setUpdatedAt(LocalDateTime.now());
                    dockRepository.save(dock);
                    return true;
                }).orElse(false);
    }

    // DELETE
    public void deleteDock(UUID id) {
        dockRepository.deleteById(id);
    }

    public void deleteDocksByNodeId(UUID nodeId) {
        dockRepository.deleteByNodeId(nodeId);
    }

    // UTILITY
    public long getTotalDockCount() {
        return dockRepository.count();
    }

    public long getAvailableDockCount() {
        return dockRepository.countByIsOccupiedFalseAndIsOperationalTrue();
    }

    public long getOccupiedDockCount() {
        return dockRepository.countByIsOccupiedTrue();
    }

    public boolean isDockAvailable(UUID id) {
        return dockRepository.findById(id)
                .map(dock -> !dock.getIsOccupied() && dock.getIsOperational())
                .orElse(false);
    }

    private DockDto convertToDto(Dock dock) {
        return modelMapper.map(dock, DockDto.class);
    }

    private Dock convertToEntity(DockDto dockDto) {
        return modelMapper.map(dockDto, Dock.class);
    }
}
