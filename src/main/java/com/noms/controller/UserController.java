package com.noms.controller;

import com.noms.dto.UserDto;
import com.noms.enums.UserRole;
import com.noms.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/users")
@Tag(name = "Users Controller", description = "APIs for users management")
@Validated
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // CREATE Operations
    @PostMapping
    @Operation(summary = "Create a new user", description = "Creates a new user in the system")
    public ResponseEntity<UserDto> createUser(@Valid @RequestBody UserDto userDto) {
        UserDto createdUser = userService.createUser(userDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdUser);
    }

    @PostMapping("/batch")
    @Operation(summary = "Create multiple users", description = "Creates multiple users in batch")
    public ResponseEntity<List<UserDto>> createUsers(@Valid @RequestBody List<UserDto> userDtos) {
        List<UserDto> createdUsers = userService.createUsers(userDtos);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdUsers);
    }

    // READ Operations
    @GetMapping
    @Operation(summary = "Get all users", description = "Retrieves all users from the system")
    public ResponseEntity<List<UserDto>> getAllUsers() {
        List<UserDto> users = userService.getAllUsers();
        return ResponseEntity.ok(users);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get user by ID", description = "Retrieves a user by their ID")
    public ResponseEntity<UserDto> getUserById(@Parameter(description = "User ID") @PathVariable UUID id) {
        Optional<UserDto> user = userService.getUserById(id);
        return user.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/username/{username}")
    @Operation(summary = "Get user by username", description = "Retrieves a user by their username")
    public ResponseEntity<UserDto> getUserByUsername(@Parameter(description = "Username") @PathVariable String username) {
        Optional<UserDto> user = userService.getUserByUsername(username);
        return user.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/email/{email}")
    @Operation(summary = "Get user by email", description = "Retrieves a user by their email")
    public ResponseEntity<UserDto> getUserByEmail(@Parameter(description = "Email") @PathVariable String email) {
        Optional<UserDto> user = userService.getUserByEmail(email);
        return user.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/node/{nodeId}")
    @Operation(summary = "Get users by node ID", description = "Retrieves all users for a specific node")
    public ResponseEntity<List<UserDto>> getUsersByNodeId(@Parameter(description = "Node ID") @PathVariable UUID nodeId) {
        List<UserDto> users = userService.getUsersByNodeId(nodeId);
        return ResponseEntity.ok(users);
    }

    @GetMapping("/role/{role}")
    @Operation(summary = "Get users by role", description = "Retrieves all users with a specific role")
    public ResponseEntity<List<UserDto>> getUsersByRole(@Parameter(description = "User role") @PathVariable UserRole role) {
        List<UserDto> users = userService.getUsersByRole(role);
        return ResponseEntity.ok(users);
    }

    @GetMapping("/active")
    @Operation(summary = "Get active users", description = "Retrieves all active users")
    public ResponseEntity<List<UserDto>> getActiveUsers() {
        List<UserDto> users = userService.getActiveUsers();
        return ResponseEntity.ok(users);
    }

    @GetMapping("/inactive")
    @Operation(summary = "Get inactive users", description = "Retrieves all inactive users")
    public ResponseEntity<List<UserDto>> getInactiveUsers() {
        List<UserDto> users = userService.getInactiveUsers();
        return ResponseEntity.ok(users);
    }

    @GetMapping("/search")
    @Operation(summary = "Search users by name", description = "Searches users by first name or last name")
    public ResponseEntity<List<UserDto>> searchUsersByName(@Parameter(description = "Search term") @RequestParam String name) {
        List<UserDto> users = userService.searchUsersByName(name);
        return ResponseEntity.ok(users);
    }

    // UPDATE Operations
    @PutMapping("/{id}")
    @Operation(summary = "Update user", description = "Updates a user completely")
    public ResponseEntity<UserDto> updateUser(@Parameter(description = "User ID") @PathVariable UUID id, 
                                            @Valid @RequestBody UserDto userDto) {
        Optional<UserDto> updatedUser = userService.updateUser(id, userDto);
        return updatedUser.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PatchMapping("/{id}")
    @Operation(summary = "Partially update user", description = "Updates only specified user fields")
    public ResponseEntity<UserDto> partialUpdateUser(@Parameter(description = "User ID") @PathVariable UUID id, 
                                                    @RequestBody UserDto userDto) {
        Optional<UserDto> updatedUser = userService.partialUpdateUser(id, userDto);
        return updatedUser.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}/password")
    @Operation(summary = "Update user password", description = "Updates a user's password")
    public ResponseEntity<Void> updateUserPassword(@Parameter(description = "User ID") @PathVariable UUID id, 
                                                  @RequestBody String newPasswordHash) {
        boolean updated = userService.updateUserPassword(id, newPasswordHash);
        return updated ? ResponseEntity.ok().build() : ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}/activate")
    @Operation(summary = "Activate user", description = "Activates a user account")
    public ResponseEntity<Void> activateUser(@Parameter(description = "User ID") @PathVariable UUID id) {
        boolean activated = userService.activateUser(id);
        return activated ? ResponseEntity.ok().build() : ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}/deactivate")
    @Operation(summary = "Deactivate user", description = "Deactivates a user account")
    public ResponseEntity<Void> deactivateUser(@Parameter(description = "User ID") @PathVariable UUID id) {
        boolean deactivated = userService.deactivateUser(id);
        return deactivated ? ResponseEntity.ok().build() : ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}/unlock")
    @Operation(summary = "Unlock user", description = "Unlocks a locked user account")
    public ResponseEntity<Void> unlockUser(@Parameter(description = "User ID") @PathVariable UUID id) {
        boolean unlocked = userService.unlockUser(id);
        return unlocked ? ResponseEntity.ok().build() : ResponseEntity.notFound().build();
    }

    // DELETE Operations
    @DeleteMapping("/{id}")
    @Operation(summary = "Delete user", description = "Deletes a user from the system")
    public ResponseEntity<Void> deleteUser(@Parameter(description = "User ID") @PathVariable UUID id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/username/{username}")
    @Operation(summary = "Delete user by username", description = "Deletes a user by username")
    public ResponseEntity<Void> deleteUserByUsername(@Parameter(description = "Username") @PathVariable String username) {
        boolean deleted = userService.deleteUserByUsername(username);
        return deleted ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/email/{email}")
    @Operation(summary = "Delete user by email", description = "Deletes a user by email")
    public ResponseEntity<Void> deleteUserByEmail(@Parameter(description = "Email") @PathVariable String email) {
        boolean deleted = userService.deleteUserByEmail(email);
        return deleted ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}/soft")
    @Operation(summary = "Soft delete user", description = "Soft deletes a user (marks as inactive)")
    public ResponseEntity<Void> softDeleteUser(@Parameter(description = "User ID") @PathVariable UUID id) {
        boolean deleted = userService.softDeleteUser(id);
        return deleted ? ResponseEntity.ok().build() : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/inactive")
    @Operation(summary = "Delete inactive users", description = "Deletes all inactive users")
    public ResponseEntity<String> deleteInactiveUsers() {
        long deletedCount = userService.deleteInactiveUsers();
        return ResponseEntity.ok("Deleted " + deletedCount + " inactive users");
    }

    // UTILITY Operations
    @GetMapping("/count")
    @Operation(summary = "Get total user count", description = "Returns the total number of users")
    public ResponseEntity<Long> getTotalUserCount() {
        long count = userService.getTotalUserCount();
        return ResponseEntity.ok(count);
    }

    @GetMapping("/count/active")
    @Operation(summary = "Get active user count", description = "Returns the number of active users")
    public ResponseEntity<Long> getActiveUserCount() {
        long count = userService.getActiveUserCount();
        return ResponseEntity.ok(count);
    }

    @GetMapping("/count/inactive")
    @Operation(summary = "Get inactive user count", description = "Returns the number of inactive users")
    public ResponseEntity<Long> getInactiveUserCount() {
        long count = userService.getInactiveUserCount();
        return ResponseEntity.ok(count);
    }

    @GetMapping("/{id}/locked")
    @Operation(summary = "Check if user is locked", description = "Checks if a user account is locked")
    public ResponseEntity<Boolean> isUserLocked(@Parameter(description = "User ID") @PathVariable UUID id) {
        boolean locked = userService.isUserLocked(id);
        return ResponseEntity.ok(locked);
    }

    @GetMapping("/exists/username/{username}")
    @Operation(summary = "Check if username exists", description = "Checks if a username already exists")
    public ResponseEntity<Boolean> existsByUsername(@Parameter(description = "Username") @PathVariable String username) {
        boolean exists = userService.existsByUsername(username);
        return ResponseEntity.ok(exists);
    }

    @GetMapping("/exists/email/{email}")
    @Operation(summary = "Check if email exists", description = "Checks if an email already exists")
    public ResponseEntity<Boolean> existsByEmail(@Parameter(description = "Email") @PathVariable String email) {
        boolean exists = userService.existsByEmail(email);
        return ResponseEntity.ok(exists);
    }
}
