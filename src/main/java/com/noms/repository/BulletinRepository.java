package com.noms.repository;

import com.noms.entity.Bulletin;
import com.noms.enums.BulletinPriority;
import com.noms.enums.BulletinStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface BulletinRepository extends JpaRepository<Bulletin, UUID> { // Changed ID type to UUID
    List<Bulletin> findByNodeId(UUID nodeId);
    List<Bulletin> findByPriority(BulletinPriority priority);
    List<Bulletin> findByStatus(BulletinStatus status);
    List<Bulletin> findByCreatedBy(UUID createdBy);
    List<Bulletin> findByReportedBy(String reportedBy);
    List<Bulletin> findByTitleContainingIgnoreCase(String title);
    void deleteByNodeId(UUID nodeId);
    long countByStatus(BulletinStatus status);
    List<Bulletin> findByEndDateBeforeAndStatus(LocalDate endDate, BulletinStatus status);
}
