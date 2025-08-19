package com.noms.repository;

import com.noms.entity.HlsdDevice;
import com.noms.enums.HlsdDeviceType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface HlsdDeviceRepository extends JpaRepository<HlsdDevice, UUID> { // Changed ID type to UUID
    List<HlsdDevice> findByNodeId(UUID nodeId);
    List<HlsdDevice> findByDeviceType(HlsdDeviceType deviceType);
    List<HlsdDevice> findByIsActiveTrue();
    List<HlsdDevice> findByAssignedBoatId(UUID assignedBoatId); // Changed ID type to UUID
    List<HlsdDevice> findByAssignedUserId(UUID assignedUserId);
    List<HlsdDevice> findByNextCalibrationDateBefore(LocalDateTime date);
    Optional<HlsdDevice> findByDeviceCode(String deviceCode);
    boolean existsByDeviceCode(String deviceCode);
    void deleteByNodeId(UUID nodeId);
    long countByIsActiveTrue(); // Added missing method
}
