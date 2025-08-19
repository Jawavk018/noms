package com.noms.repository;

import com.noms.entity.User;
import com.noms.enums.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<User, UUID> { // Changed ID type to UUID
    
    // Basic JPA methods are inherited from JpaRepository:
    // - findAll()
    // - findById(UUID id)
    // - save(User entity)
    // - saveAll(Iterable<User> entities)
    // - deleteById(UUID id)
    // - delete(User entity)
    // - deleteAll(Iterable<User> entities)
    // - deleteAllById(Iterable<UUID> ids)
    // - count()
    // - existsById(UUID id)
    
    // Basic finders
    Optional<User> findByUsername(String username);
    Optional<User> findByEmail(String email);
    
    // Node-based queries
    List<User> findByNodeId(UUID nodeId);
    List<User> findByNodeName(String nodeName);
    
    // Role-based queries
    List<User> findByRole(UserRole role);
    
    // Status-based queries
    List<User> findByIsActiveTrue();
    List<User> findByIsActiveFalse();
    
    // Search queries
    List<User> findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(String firstName, String lastName);
    List<User> findByUsernameContainingIgnoreCase(String username);
    List<User> findByEmailContainingIgnoreCase(String email);
    
    // Existence checks
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);
    
    // Count queries
    long countByIsActiveTrue();
    long countByIsActiveFalse();
    long countByRole(UserRole role);
    long countByNodeId(UUID nodeId);
    
    // Date-based queries
    List<User> findByCreatedAtBetween(LocalDateTime startDate, LocalDateTime endDate);
    List<User> findByLastLoginBetween(LocalDateTime startDate, LocalDateTime endDate);
    List<User> findByLastLoginIsNull(); // Users who never logged in
    
    // Security-related queries
    List<User> findByFailedLoginAttemptsGreaterThan(Integer attempts);
    List<User> findByLockedUntilIsNotNullAndLockedUntilAfter(LocalDateTime currentTime);
    List<User> findByTwoFactorEnabledTrue();
    
    // Custom queries
    @Query("SELECT u FROM User u WHERE u.isActive = true AND u.nodeId = :nodeId AND u.role = :role")
    List<User> findActiveUsersByNodeAndRole(@Param("nodeId") UUID nodeId, @Param("role") UserRole role);
    
    @Query("SELECT u FROM User u WHERE u.lastLogin < :cutoffDate OR u.lastLogin IS NULL")
    List<User> findInactiveUsersSince(@Param("cutoffDate") LocalDateTime cutoffDate);
    
    @Query("SELECT u FROM User u WHERE u.lockedUntil IS NOT NULL AND u.lockedUntil > :currentTime")
    List<User> findCurrentlyLockedUsers(@Param("currentTime") LocalDateTime currentTime);
    
    @Query("SELECT COUNT(u) FROM User u WHERE u.createdAt >= :startDate")
    long countUsersCreatedSince(@Param("startDate") LocalDateTime startDate);
}
