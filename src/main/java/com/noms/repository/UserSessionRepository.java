package com.noms.repository;

import com.noms.entity.UserSession;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserSessionRepository extends JpaRepository<UserSession, UUID> {
    
    // Basic JPA methods are inherited from JpaRepository:
    // - findAll()
    // - findById(UUID id)
    // - save(UserSession entity)
    // - deleteById(UUID id)
    // - delete(UserSession entity)
    // - count()
    // - existsById(UUID id)
    
    // Custom query methods
    List<UserSession> findByUserId(UUID userId);
    Optional<UserSession> findBySessionToken(String sessionToken);
    List<UserSession> findByExpiresAtAfter(LocalDateTime dateTime);
    List<UserSession> findByExpiresAtBefore(LocalDateTime dateTime);
    void deleteByUserId(UUID userId);
    void deleteByExpiresAtBefore(LocalDateTime dateTime);
    long countByExpiresAtAfter(LocalDateTime dateTime);
}
