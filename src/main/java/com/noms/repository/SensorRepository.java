package com.noms.repository;

import com.noms.entity.Sensor;
import com.noms.enums.SensorType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface SensorRepository extends JpaRepository<Sensor, UUID> {
    
    // Basic JPA methods are inherited from JpaRepository:
    // - findAll()
    // - findById(UUID id)
    // - save(Sensor entity)
    // - saveAll(Iterable<Sensor> entities)
    // - deleteById(UUID id)
    // - delete(Sensor entity)
    // - deleteAll(Iterable<Sensor> entities)
    // - deleteAllById(Iterable<UUID> ids)
    // - count()
    // - existsById(UUID id)
    
    // Custom query methods
    List<Sensor> findByNodeId(UUID nodeId);
    List<Sensor> findBySensorType(SensorType sensorType);
    List<Sensor> findByIsActiveTrue();
    List<Sensor> findByIsActiveFalse();
    List<Sensor> findByDockId(UUID dockId);
    List<Sensor> findByMooringId(UUID mooringId);
    Optional<Sensor> findByNodeIdAndSensorCode(UUID nodeId, String sensorCode);
    List<Sensor> findByNextCalibrationDateBefore(LocalDateTime date);
    List<Sensor> findByCalibrationDateBetween(LocalDateTime startDate, LocalDateTime endDate);
    void deleteByNodeId(UUID nodeId);
    long countByIsActiveTrue();
    long countByIsActiveFalse();
    long countBySensorType(SensorType sensorType);
    long countByNodeId(UUID nodeId);
}
