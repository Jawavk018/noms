package com.noms.controller;

import com.noms.dto.UserSessionDto;
import com.noms.service.UserSessionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/user-sessions")
@Tag(name = "User Sessions Controller", description = "APIs for user session management")
@Validated
public class UserSessionController {

    private final UserSessionService userSessionService;

    public UserSessionController(UserSessionService userSessionService) {
        this.userSessionService = userSessionService;
    }

    // CREATE Operations
    @PostMapping
    @Operation(summary = "Create a new user session", description = "Creates a new user session in the system")
    public ResponseEntity<UserSessionDto> createUserSession(@Valid @RequestBody UserSessionDto userSessionDto) {
        UserSessionDto createdSession = userSessionService.createUserSession(userSessionDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdSession);
    }

    // READ Operations
    @GetMapping
    @Operation(summary = "Get all user sessions", description = "Retrieves all user sessions from the system")
    public ResponseEntity<List<UserSessionDto>> getAllUserSessions() {
        List<UserSessionDto> sessions = userSessionService.getAllUserSessions();
        return ResponseEntity.ok(sessions);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get user session by ID", description = "Retrieves a user session by its ID")
    public ResponseEntity<UserSessionDto> getUserSessionById(@Parameter(description = "Session ID") @PathVariable UUID id) {
        Optional<UserSessionDto> session = userSessionService.getUserSessionById(id);
        return session.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/user/{userId}")
    @Operation(summary = "Get user sessions by user ID", description = "Retrieves all sessions for a specific user")
    public ResponseEntity<List<UserSessionDto>> getUserSessionsByUserId(@Parameter(description = "User ID") @PathVariable UUID userId) {
        List<UserSessionDto> sessions = userSessionService.getUserSessionsByUserId(userId);
        return ResponseEntity.ok(sessions);
    }

    @GetMapping("/token/{sessionToken}")
    @Operation(summary = "Get user session by token", description = "Retrieves a user session by its token")
    public ResponseEntity<UserSessionDto> getUserSessionByToken(@Parameter(description = "Session token") @PathVariable String sessionToken) {
        Optional<UserSessionDto> session = userSessionService.getUserSessionByToken(sessionToken);
        return session.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/active")
    @Operation(summary = "Get active user sessions", description = "Retrieves all active user sessions")
    public ResponseEntity<List<UserSessionDto>> getActiveUserSessions() {
        List<UserSessionDto> sessions = userSessionService.getActiveUserSessions();
        return ResponseEntity.ok(sessions);
    }

    @GetMapping("/expired")
    @Operation(summary = "Get expired user sessions", description = "Retrieves all expired user sessions")
    public ResponseEntity<List<UserSessionDto>> getExpiredUserSessions() {
        List<UserSessionDto> sessions = userSessionService.getExpiredUserSessions();
        return ResponseEntity.ok(sessions);
    }

    // UPDATE Operations
    @PutMapping("/{id}")
    @Operation(summary = "Update user session", description = "Updates a user session completely")
    public ResponseEntity<UserSessionDto> updateUserSession(@Parameter(description = "Session ID") @PathVariable UUID id,
                                                           @Valid @RequestBody UserSessionDto userSessionDto) {
        Optional<UserSessionDto> updatedSession = userSessionService.updateUserSession(id, userSessionDto);
        return updatedSession.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}/extend")
    @Operation(summary = "Extend session", description = "Extends a user session with new expiry time")
    public ResponseEntity<Void> extendSession(@Parameter(description = "Session ID") @PathVariable UUID id,
                                            @Parameter(description = "New expiry time") @RequestParam LocalDateTime newExpiryTime) {
        boolean extended = userSessionService.extendSession(id, newExpiryTime);
        return extended ? ResponseEntity.ok().build() : ResponseEntity.notFound().build();
    }

    // DELETE Operations
    @DeleteMapping("/{id}")
    @Operation(summary = "Delete user session", description = "Deletes a user session from the system")
    public ResponseEntity<Void> deleteUserSession(@Parameter(description = "Session ID") @PathVariable UUID id) {
        userSessionService.deleteUserSession(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/user/{userId}")
    @Operation(summary = "Delete user sessions by user ID", description = "Deletes all sessions for a specific user")
    public ResponseEntity<Void> deleteUserSessionsByUserId(@Parameter(description = "User ID") @PathVariable UUID userId) {
        userSessionService.deleteUserSessionsByUserId(userId);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/expired")
    @Operation(summary = "Delete expired sessions", description = "Deletes all expired user sessions")
    public ResponseEntity<Void> deleteExpiredSessions() {
        userSessionService.deleteExpiredSessions();
        return ResponseEntity.noContent().build();
    }

    // UTILITY Operations
    @GetMapping("/validate/{sessionToken}")
    @Operation(summary = "Validate session", description = "Checks if a session token is valid")
    public ResponseEntity<Boolean> isSessionValid(@Parameter(description = "Session token") @PathVariable String sessionToken) {
        boolean valid = userSessionService.isSessionValid(sessionToken);
        return ResponseEntity.ok(valid);
    }

    @GetMapping("/count/active")
    @Operation(summary = "Get active session count", description = "Returns the number of active sessions")
    public ResponseEntity<Long> getActiveSessionCount() {
        long count = userSessionService.getActiveSessionCount();
        return ResponseEntity.ok(count);
    }
}
