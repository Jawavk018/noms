package com.noms.repository;

import com.noms.entity.Node;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface NodeRepository extends JpaRepository<Node, UUID> {
    
    // Basic JPA methods are inherited from JpaRepository:
    // - findAll()
    // - findById(UUID id)
    // - save(Node entity)
    // - saveAll(Iterable<Node> entities)
    // - deleteById(UUID id)
    // - delete(Node entity)
    // - deleteAll(Iterable<Node> entities)
    // - deleteAllById(Iterable<UUID> ids)
    // - count()
    // - existsById(UUID id)
    
    // Custom query methods
    Optional<Node> findByCode(String code);
    List<Node> findByNameContainingIgnoreCase(String name);
    List<Node> findByLocationLatBetweenAndLocationLngBetween(
        BigDecimal minLat, BigDecimal maxLat, BigDecimal minLng, BigDecimal maxLng);
    boolean existsByCode(String code);
}
