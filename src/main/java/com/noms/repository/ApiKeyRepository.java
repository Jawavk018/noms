package com.noms.repository;

import com.noms.entity.ApiKey;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ApiKeyRepository extends JpaRepository<ApiKey, UUID> {
    
    // Basic JPA methods are inherited from JpaRepository:
    // - findAll()
    // - findById(UUID id)
    // - save(ApiKey entity)
    // - deleteById(UUID id)
    // - delete(ApiKey entity)
    // - count()
    // - existsById(UUID id)
    
    // Custom query methods
    List<ApiKey> findByNodeId(UUID nodeId);
    List<ApiKey> findByCreatedBy(UUID createdBy);
    List<ApiKey> findByIsActiveTrue();
    List<ApiKey> findByExpiresAtBefore(LocalDateTime dateTime);
    Optional<ApiKey> findByKeyHash(String keyHash);
    void deleteByExpiresAtBefore(LocalDateTime dateTime);
    long countByIsActiveTrue();
}
