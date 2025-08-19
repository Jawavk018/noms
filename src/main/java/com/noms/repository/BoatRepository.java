package com.noms.repository;

import com.noms.entity.Boat;
import com.noms.enums.BoatStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface BoatRepository extends JpaRepository<Boat, UUID> {
    
    // Basic JPA methods are inherited from JpaRepository:
    // - findAll()
    // - findById(UUID id)
    // - save(Boat entity)
    // - saveAll(Iterable<Boat> entities)
    // - deleteById(UUID id)
    // - delete(Boat entity)
    // - deleteAll(Iterable<Boat> entities)
    // - deleteAllById(Iterable<UUID> ids)
    // - count()
    // - existsById(UUID id)
    
    // Custom query methods
    Optional<Boat> findByRegistrationNumber(String registrationNumber);
    List<Boat> findByOwnerId(UUID ownerId);
    List<Boat> findByNodeId(UUID nodeId);
    List<Boat> findByStatus(BoatStatus status);
    List<Boat> findByBoatType(String boatType);
    List<Boat> findByNameContainingIgnoreCase(String name);
    List<Boat> findByManufacturer(String manufacturer);
    List<Boat> findByYearBuilt(Integer yearBuilt);
    void deleteByOwnerId(UUID ownerId);
    boolean existsByRegistrationNumber(String registrationNumber);
    long countByStatus(BoatStatus status);
    long countByOwnerId(UUID ownerId);
}
