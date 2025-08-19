package com.noms.service;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.noms.dto.UserSessionDto;
import com.noms.entity.UserSession;
import com.noms.repository.UserSessionRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
public class UserSessionService {

    private final UserSessionRepository userSessionRepository;
    private final ModelMapper modelMapper;

    public UserSessionService(UserSessionRepository userSessionRepository, ModelMapper modelMapper) {
        this.userSessionRepository = userSessionRepository;
        this.modelMapper = modelMapper;
    }

    // CREATE
    public UserSessionDto createUserSession(UserSessionDto userSessionDto) {
        UserSession userSession = convertToEntity(userSessionDto);
        userSession.setId(null);
        userSession.setCreatedAt(LocalDateTime.now());
        UserSession saved = userSessionRepository.save(userSession);
        return convertToDto(saved);
    }

    // READ
    public List<UserSessionDto> getAllUserSessions() {
        return userSessionRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public Optional<UserSessionDto> getUserSessionById(UUID id) {
        return userSessionRepository.findById(id).map(this::convertToDto);
    }

    public List<UserSessionDto> getUserSessionsByUserId(UUID userId) {
        return userSessionRepository.findByUserId(userId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public Optional<UserSessionDto> getUserSessionByToken(String sessionToken) {
        return userSessionRepository.findBySessionToken(sessionToken).map(this::convertToDto);
    }

    public List<UserSessionDto> getActiveUserSessions() {
        return userSessionRepository.findByExpiresAtAfter(LocalDateTime.now()).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public List<UserSessionDto> getExpiredUserSessions() {
        return userSessionRepository.findByExpiresAtBefore(LocalDateTime.now()).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    // UPDATE
    public Optional<UserSessionDto> updateUserSession(UUID id, UserSessionDto userSessionDto) {
        return userSessionRepository.findById(id)
                .map(existing -> {
                    existing.setUserId(userSessionDto.getUserId());
                    existing.setSessionToken(userSessionDto.getSessionToken());
                    existing.setExpiresAt(userSessionDto.getExpiresAt());
                    return convertToDto(userSessionRepository.save(existing));
                });
    }

    public boolean extendSession(UUID id, LocalDateTime newExpiryTime) {
        return userSessionRepository.findById(id)
                .map(session -> {
                    session.setExpiresAt(newExpiryTime);
                    userSessionRepository.save(session);
                    return true;
                }).orElse(false);
    }

    // DELETE
    public void deleteUserSession(UUID id) {
        userSessionRepository.deleteById(id);
    }

    public void deleteUserSessionsByUserId(UUID userId) {
        userSessionRepository.deleteByUserId(userId);
    }

    public void deleteExpiredSessions() {
        userSessionRepository.deleteByExpiresAtBefore(LocalDateTime.now());
    }

    public boolean isSessionValid(String sessionToken) {
        return userSessionRepository.findBySessionToken(sessionToken)
                .map(session -> session.getExpiresAt().isAfter(LocalDateTime.now()))
                .orElse(false);
    }

    // UTILITY
    public long getActiveSessionCount() {
        return userSessionRepository.countByExpiresAtAfter(LocalDateTime.now());
    }

    private UserSessionDto convertToDto(UserSession userSession) {
        return modelMapper.map(userSession, UserSessionDto.class);
    }

    private UserSession convertToEntity(UserSessionDto userSessionDto) {
        return modelMapper.map(userSessionDto, UserSession.class);
    }
}
