package com.noms.service;

import org.modelmapper.ModelMapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.noms.dto.UserDto;
import com.noms.entity.User;
import com.noms.enums.UserRole;
import com.noms.repository.UserRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
public class UserService {

    private final UserRepository userRepository;  
    private final ModelMapper modelMapper;  
    private final PasswordEncoder passwordEncoder;
    
    public UserService(UserRepository userRepository, ModelMapper modelMapper, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.modelMapper = modelMapper;
        this.passwordEncoder = passwordEncoder;
    }

    // CREATE Operations
    
    /**
     * Create a new user
     */
    public UserDto createUser(UserDto userDto) {
        try {
            User user = convertToEntity(userDto);
            user.setId(null);
            user.setCreatedAt(LocalDateTime.now());
            user.setIsActive(true);
            user.setFailedLoginAttempts(0);
            user.setTwoFactorEnabled(false);
            
            // Hash password safely
            String hashedPassword = passwordEncoder.encode(userDto.getPassword());
            user.setPasswordHash(hashedPassword);

            User savedUser = userRepository.save(user);
            return convertToDto(savedUser);
        } catch (Exception e) {
            // LOG and rethrow or return proper error
            e.printStackTrace();
            throw new RuntimeException("User creation failed: " + e.getMessage());
        }
    }


  

    
    /**
     * Create multiple users in batch
     */
    public List<UserDto> createUsers(List<UserDto> userDtos) {
        List<User> users = userDtos.stream()
                .map(this::convertToEntity)
                .peek(user -> {
                    user.setId(null);
                    user.setCreatedAt(LocalDateTime.now());
                    user.setUpdatedAt(LocalDateTime.now());
                    user.setIsActive(true);
                    user.setFailedLoginAttempts(0);
                    user.setTwoFactorEnabled(false);
                })
                .collect(Collectors.toList());
        
        List<User> savedUsers = userRepository.saveAll(users);
        return savedUsers.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    // READ Operations
    
    /**
     * Get all users (existing method - preserved)
     */
    public List<UserDto> getAllUsers() {
        List<User> users = userRepository.findAll();
        return users.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    /**
     * Get user by ID
     */
    public Optional<UserDto> getUserById(UUID id) {
        return userRepository.findById(id)
                .map(this::convertToDto);
    }

    /**
     * Get user by username
     */
    public Optional<UserDto> getUserByUsername(String username) {
        return userRepository.findByUsername(username)
                .map(this::convertToDto);
    }

    /**
     * Get user by email
     */
    public Optional<UserDto> getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .map(this::convertToDto);
    }

    /**
     * Get users by node ID
     */
    public List<UserDto> getUsersByNodeId(UUID nodeId) {
        List<User> users = userRepository.findByNodeId(nodeId);
        return users.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    /**
     * Get users by role
     */
    public List<UserDto> getUsersByRole(UserRole role) {
        List<User> users = userRepository.findByRole(role);
        return users.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    /**
     * Get active users only
     */
    public List<UserDto> getActiveUsers() {
        List<User> users = userRepository.findByIsActiveTrue();
        return users.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    /**
     * Get inactive users only
     */
    public List<UserDto> getInactiveUsers() {
        List<User> users = userRepository.findByIsActiveFalse();
        return users.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    /**
     * Search users by name (first name or last name)
     */
    public List<UserDto> searchUsersByName(String name) {
        List<User> users = userRepository.findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(name, name);
        return users.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    /**
     * Check if user exists by username
     */
    public boolean existsByUsername(String username) {
        return userRepository.existsByUsername(username);
    }

    /**
     * Check if user exists by email
     */
    public boolean existsByEmail(String email) {
        return userRepository.existsByEmail(email);
    }

    // UPDATE Operations
    
    /**
     * Update user
     */
    public Optional<UserDto> updateUser(UUID id, UserDto userDto) {
        return userRepository.findById(id)
                .map(existingUser -> {
                    // Update fields while preserving system fields
                    existingUser.setUsername(userDto.getUsername());
                    existingUser.setEmail(userDto.getEmail());
                    existingUser.setFirstName(userDto.getFirstName());
                    existingUser.setLastName(userDto.getLastName());
                    existingUser.setPhone(userDto.getPhone());
                    existingUser.setRole(userDto.getRole());
                    existingUser.setNodeId(userDto.getNodeId());
                    existingUser.setNodeName(userDto.getNodeName());
                    existingUser.setIsActive(userDto.getIsActive());
                    existingUser.setSessionTimeout(userDto.getSessionTimeout());
                    existingUser.setProfileImageUrl(userDto.getProfileImageUrl());
                    existingUser.setPreferences(userDto.getPreferences());
                    existingUser.setTimezone(userDto.getTimezone());
                    existingUser.setTwoFactorEnabled(userDto.getTwoFactorEnabled());
                    existingUser.setUpdatedAt(LocalDateTime.now());
                    
                    User savedUser = userRepository.save(existingUser);
                    return convertToDto(savedUser);
                });
    }

    /**
     * Partial update user (only non-null fields)
     */
    public Optional<UserDto> partialUpdateUser(UUID id, UserDto userDto) {
        return userRepository.findById(id)
                .map(existingUser -> {
                    if (userDto.getUsername() != null) {
                        existingUser.setUsername(userDto.getUsername());
                    }
                    if (userDto.getEmail() != null) {
                        existingUser.setEmail(userDto.getEmail());
                    }
                    if (userDto.getFirstName() != null) {
                        existingUser.setFirstName(userDto.getFirstName());
                    }
                    if (userDto.getLastName() != null) {
                        existingUser.setLastName(userDto.getLastName());
                    }
                    if (userDto.getPhone() != null) {
                        existingUser.setPhone(userDto.getPhone());
                    }
                    if (userDto.getRole() != null) {
                        existingUser.setRole(userDto.getRole());
                    }
                    if (userDto.getNodeId() != null) {
                        existingUser.setNodeId(userDto.getNodeId());
                    }
                    if (userDto.getNodeName() != null) {
                        existingUser.setNodeName(userDto.getNodeName());
                    }
                    if (userDto.getIsActive() != null) {
                        existingUser.setIsActive(userDto.getIsActive());
                    }
                    if (userDto.getSessionTimeout() != null) {
                        existingUser.setSessionTimeout(userDto.getSessionTimeout());
                    }
                    if (userDto.getProfileImageUrl() != null) {
                        existingUser.setProfileImageUrl(userDto.getProfileImageUrl());
                    }
                    if (userDto.getPreferences() != null) {
                        existingUser.setPreferences(userDto.getPreferences());
                    }
                    if (userDto.getTimezone() != null) {
                        existingUser.setTimezone(userDto.getTimezone());
                    }
                    if (userDto.getTwoFactorEnabled() != null) {
                        existingUser.setTwoFactorEnabled(userDto.getTwoFactorEnabled());
                    }
                    
                    existingUser.setUpdatedAt(LocalDateTime.now());
                    User savedUser = userRepository.save(existingUser);
                    return convertToDto(savedUser);
                });
    }

    /**
     * Update user password
     */
    public boolean updateUserPassword(UUID id, String newPasswordHash) {
        return userRepository.findById(id)
                .map(user -> {
                    user.setPasswordHash(newPasswordHash);
                    user.setLastPasswordChange(LocalDateTime.now());
                    user.setFailedLoginAttempts(0); // Reset failed attempts
                    user.setLockedUntil(null); // Unlock if locked
                    user.setUpdatedAt(LocalDateTime.now());
                    userRepository.save(user);
                    return true;
                })
                .orElse(false);
    }

    /**
     * Update last login time
     */
    public boolean updateLastLogin(UUID id) {
        return userRepository.findById(id)
                .map(user -> {
                    user.setLastLogin(LocalDateTime.now());
                    user.setFailedLoginAttempts(0); // Reset on successful login
                    user.setUpdatedAt(LocalDateTime.now());
                    userRepository.save(user);
                    return true;
                })
                .orElse(false);
    }

    /**
     * Increment failed login attempts
     */
    public boolean incrementFailedLoginAttempts(UUID id) {
        return userRepository.findById(id)
                .map(user -> {
                    int attempts = user.getFailedLoginAttempts() + 1;
                    user.setFailedLoginAttempts(attempts);
                    
                    // Lock user after 5 failed attempts for 30 minutes
                    if (attempts >= 5) {
                        user.setLockedUntil(LocalDateTime.now().plusMinutes(30));
                    }
                    
                    user.setUpdatedAt(LocalDateTime.now());
                    userRepository.save(user);
                    return true;
                })
                .orElse(false);
    }

    /**
     * Activate user
     */
    public boolean activateUser(UUID id) {
        return userRepository.findById(id)
                .map(user -> {
                    user.setIsActive(true);
                    user.setUpdatedAt(LocalDateTime.now());
                    userRepository.save(user);
                    return true;
                })
                .orElse(false);
    }

    /**
     * Deactivate user
     */
    public boolean deactivateUser(UUID id) {
        return userRepository.findById(id)
                .map(user -> {
                    user.setIsActive(false);
                    user.setUpdatedAt(LocalDateTime.now());
                    userRepository.save(user);
                    return true;
                })
                .orElse(false);
    }

    /**
     * Unlock user account
     */
    public boolean unlockUser(UUID id) {
        return userRepository.findById(id)
                .map(user -> {
                    user.setLockedUntil(null);
                    user.setFailedLoginAttempts(0);
                    user.setUpdatedAt(LocalDateTime.now());
                    userRepository.save(user);
                    return true;
                })
                .orElse(false);
    }

    // DELETE Operations
    
    /**
     * Delete user (existing method - preserved)
     */
    public void deleteUser(UUID id) {
        userRepository.deleteById(id);
    }

    /**
     * Delete user by username
     */
    public boolean deleteUserByUsername(String username) {
        return userRepository.findByUsername(username)
                .map(user -> {
                    userRepository.delete(user);
                    return true;
                })
                .orElse(false);
    }

    /**
     * Delete user by email
     */
    public boolean deleteUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .map(user -> {
                    userRepository.delete(user);
                    return true;
                })
                .orElse(false);
    }

    /**
     * Soft delete user (mark as inactive instead of actual deletion)
     */
    public boolean softDeleteUser(UUID id) {
        return deactivateUser(id);
    }

    /**
     * Delete multiple users
     */
    public void deleteUsers(List<UUID> ids) {
        userRepository.deleteAllById(ids);
    }

    /**
     * Delete all inactive users
     */
    public long deleteInactiveUsers() {
        List<User> inactiveUsers = userRepository.findByIsActiveFalse();
        long count = inactiveUsers.size();
        userRepository.deleteAll(inactiveUsers);
        return count;
    }

    // UTILITY Methods
    
    /**
     * Get total user count
     */
    public long getTotalUserCount() {
        return userRepository.count();
    }

    /**
     * Get active user count
     */
    public long getActiveUserCount() {
        return userRepository.countByIsActiveTrue();
    }

    /**
     * Get inactive user count
     */
    public long getInactiveUserCount() {
        return userRepository.countByIsActiveFalse();
    }

    /**
     * Check if user is locked
     */
    public boolean isUserLocked(UUID id) {
        return userRepository.findById(id)
                .map(user -> user.getLockedUntil() != null && user.getLockedUntil().isAfter(LocalDateTime.now()))
                .orElse(false);
    }

    /**
     * Get users with pagination
     */
    public List<UserDto> getUsersWithPagination(int page, int size) {
        // Note: For full pagination support, you'd typically use Pageable
        // This is a simple implementation
        List<User> allUsers = userRepository.findAll();
        int start = page * size;
        int end = Math.min(start + size, allUsers.size());
        
        if (start >= allUsers.size()) {
            return List.of();
        }
        
        return allUsers.subList(start, end).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    // CONVERSION Methods
    
    /**
     * Convert User entity to UserDto (existing method - enhanced)
     */
    private UserDto convertToDto(User user) {
        UserDto dto = modelMapper.map(user, UserDto.class);
        
        // Handle any custom mapping if needed
        if (user.getNodeId() != null) {
            dto.setNodeId(user.getNodeId());
        }
        if (user.getNodeName() != null) {
            dto.setNodeName(user.getNodeName());
        }
        
        return dto;
    }

    /**
     * Convert UserDto to User entity
     */
    private User convertToEntity(UserDto userDto) {
        User user = new User();

        user.setId(userDto.getId());
        user.setUsername(userDto.getUsername());
        user.setEmail(userDto.getEmail());
        
        // 👇 Only hash if password is provided
        if (userDto.getPassword() != null && !userDto.getPassword().isEmpty()) {
            String hashedPassword = passwordEncoder.encode(userDto.getPassword());
            user.setPasswordHash(hashedPassword);
        }

        user.setFirstName(userDto.getFirstName());
        user.setLastName(userDto.getLastName());
        user.setPhone(userDto.getPhone());
        user.setRole(userDto.getRole());
        user.setNodeId(userDto.getNodeId());
        user.setNodeName(userDto.getNodeName());
        user.setIsActive(userDto.getIsActive() != null ? userDto.getIsActive() : true);
        user.setLastLogin(userDto.getLastLogin());
        user.setLastPasswordChange(userDto.getLastPasswordChange());
        user.setFailedLoginAttempts(userDto.getFailedLoginAttempts() != null ? userDto.getFailedLoginAttempts() : 0);
        user.setLockedUntil(userDto.getLockedUntil());
        user.setTwoFactorEnabled(userDto.getTwoFactorEnabled() != null ? userDto.getTwoFactorEnabled() : false);
        user.setTimezone(userDto.getTimezone() != null ? userDto.getTimezone() : "UTC");
        user.setSessionTimeout(userDto.getSessionTimeout());
        user.setProfileImageUrl(userDto.getProfileImageUrl());
        user.setPreferences(userDto.getPreferences());
        
        user.setCreatedAt(userDto.getCreatedAt());
        user.setUpdatedAt(userDto.getUpdatedAt());

        return user;
    }

}
