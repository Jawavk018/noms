package com.noms.repository;

import com.noms.entity.Dock;
import com.noms.enums.DockType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface DockRepository extends JpaRepository<Dock, UUID> {
    
    // Basic JPA methods are inherited from JpaRepository:
    // - findAll()
    // - findById(UUID id)
    // - save(Dock entity)
    // - saveAll(Iterable<Dock> entities)
    // - deleteById(UUID id)
    // - delete(Dock entity)
    // - deleteAll(Iterable<Dock> entities)
    // - deleteAllById(Iterable<UUID> ids)
    // - count()
    // - existsById(UUID id)
    
    // Custom query methods
    List<Dock> findByNodeId(UUID nodeId);
    List<Dock> findByDockType(DockType dockType);
    List<Dock> findByIsOccupiedFalseAndIsOperationalTrue();
    List<Dock> findByIsOccupiedTrue();
    List<Dock> findByIsOperationalTrue();
    List<Dock> findByDailyRateBetween(BigDecimal minRate, BigDecimal maxRate);
    Optional<Dock> findByNodeIdAndDockNumber(UUID nodeId, String dockNumber);
    void deleteByNodeId(UUID nodeId);
    long countByIsOccupiedFalseAndIsOperationalTrue();
    long countByIsOccupiedTrue();
}
