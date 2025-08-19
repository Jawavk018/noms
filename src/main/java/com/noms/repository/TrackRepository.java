package com.noms.repository;

import com.noms.entity.Track;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface TrackRepository extends JpaRepository<Track, UUID> {
    
    // Basic JPA methods are inherited from JpaRepository:
    // - findAll()
    // - findById(UUID id)
    // - save(Track entity)
    // - saveAll(Iterable<Track> entities)
    // - deleteById(UUID id)
    // - delete(Track entity)
    // - deleteAll(Iterable<Track> entities)
    // - deleteAllById(Iterable<UUID> ids)
    // - count()
    // - existsById(UUID id)
    
    // Custom query methods
    List<Track> findByBoatIdOrderByTimestampDesc(UUID boatId);
    List<Track> findByNodeId(UUID nodeId);
    List<Track> findByBoatIdAndTimestampBetweenOrderByTimestampDesc(UUID boatId, LocalDateTime startTime, LocalDateTime endTime);
    List<Track> findTop10ByBoatIdOrderByTimestampDesc(UUID boatId);
    Optional<Track> findFirstByBoatIdOrderByTimestampDesc(UUID boatId);
    List<Track> findByLocationLatBetweenAndLocationLngBetween(BigDecimal minLat, BigDecimal maxLat, BigDecimal minLng, BigDecimal maxLng);
    List<Track> findByTimestampBetween(LocalDateTime startTime, LocalDateTime endTime);
    void deleteByBoatId(UUID boatId);
    void deleteByTimestampBefore(LocalDateTime beforeDate);
    long countByBoatId(UUID boatId);
    long countByNodeId(UUID nodeId);
}
