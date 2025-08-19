package com.noms.repository;

import com.noms.entity.Mooring;
import com.noms.enums.MooringType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface MooringRepository extends JpaRepository<Mooring, UUID> { // Changed ID type to UUID
    List<Mooring> findByNodeId(UUID nodeId);
    List<Mooring> findByMooringType(MooringType mooringType);
    List<Mooring> findByIsAvailableTrue();
    List<Mooring> findByAssignedBoatId(UUID assignedBoatId); // Changed ID type to UUID
    List<Mooring> findByNextInspectionDueBefore(LocalDateTime date);
    Optional<Mooring> findByMooringCode(String mooringCode);
    boolean existsByMooringCode(String mooringCode);
    void deleteByNodeId(UUID nodeId);
    long countByIsAvailableTrue();
    long countByMooringType(MooringType mooringType);
}
