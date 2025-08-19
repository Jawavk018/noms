package com.noms.service;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.noms.dto.ApiKeyDto;
import com.noms.entity.ApiKey;
import com.noms.repository.ApiKeyRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
public class ApiKeyService {

    private final ApiKeyRepository apiKeyRepository;
    private final ModelMapper modelMapper;

    public ApiKeyService(ApiKeyRepository apiKeyRepository, ModelMapper modelMapper) {
        this.apiKeyRepository = apiKeyRepository;
        this.modelMapper = modelMapper;
    }

    // CREATE
    public ApiKeyDto createApiKey(ApiKeyDto apiKeyDto) {
        ApiKey apiKey = convertToEntity(apiKeyDto);
        apiKey.setId(null);
        apiKey.setCreatedAt(LocalDateTime.now());
        apiKey.setIsActive(true);
        ApiKey saved = apiKeyRepository.save(apiKey);
        return convertToDto(saved);
    }

    // READ
    public List<ApiKeyDto> getAllApiKeys() {
        return apiKeyRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public Optional<ApiKeyDto> getApiKeyById(UUID id) {
        return apiKeyRepository.findById(id).map(this::convertToDto);
    }

    public List<ApiKeyDto> getApiKeysByNodeId(UUID nodeId) {
        return apiKeyRepository.findByNodeId(nodeId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public List<ApiKeyDto> getApiKeysByCreatedBy(UUID createdBy) {
        return apiKeyRepository.findByCreatedBy(createdBy).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public List<ApiKeyDto> getActiveApiKeys() {
        return apiKeyRepository.findByIsActiveTrue().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public List<ApiKeyDto> getExpiredApiKeys() {
        return apiKeyRepository.findByExpiresAtBefore(LocalDateTime.now()).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    // UPDATE
    public Optional<ApiKeyDto> updateApiKey(UUID id, ApiKeyDto apiKeyDto) {
        return apiKeyRepository.findById(id)
                .map(existing -> {
                    existing.setKeyName(apiKeyDto.getKeyName());
                    existing.setKeyHash(apiKeyDto.getKeyHash());
                    existing.setNodeId(apiKeyDto.getNodeId());
                    existing.setPermissions(apiKeyDto.getPermissions());
                    existing.setExpiresAt(apiKeyDto.getExpiresAt());
                    existing.setIsActive(apiKeyDto.getIsActive());
                    return convertToDto(apiKeyRepository.save(existing));
                });
    }

    public boolean updateLastUsed(UUID id) {
        return apiKeyRepository.findById(id)
                .map(apiKey -> {
                    apiKey.setLastUsedAt(LocalDateTime.now());
                    apiKeyRepository.save(apiKey);
                    return true;
                }).orElse(false);
    }

    public boolean activateApiKey(UUID id) {
        return apiKeyRepository.findById(id)
                .map(apiKey -> {
                    apiKey.setIsActive(true);
                    apiKeyRepository.save(apiKey);
                    return true;
                }).orElse(false);
    }

    public boolean deactivateApiKey(UUID id) {
        return apiKeyRepository.findById(id)
                .map(apiKey -> {
                    apiKey.setIsActive(false);
                    apiKeyRepository.save(apiKey);
                    return true;
                }).orElse(false);
    }

    // DELETE
    public void deleteApiKey(UUID id) {
        apiKeyRepository.deleteById(id);
    }

    public void deleteExpiredApiKeys() {
        apiKeyRepository.deleteByExpiresAtBefore(LocalDateTime.now());
    }

    // UTILITY
    public boolean isApiKeyValid(String keyHash) {
        return apiKeyRepository.findByKeyHash(keyHash)
                .map(apiKey -> apiKey.getIsActive() && 
                    (apiKey.getExpiresAt() == null || apiKey.getExpiresAt().isAfter(LocalDateTime.now())))
                .orElse(false);
    }

    public long getActiveApiKeyCount() {
        return apiKeyRepository.countByIsActiveTrue();
    }

    private ApiKeyDto convertToDto(ApiKey apiKey) {
        return modelMapper.map(apiKey, ApiKeyDto.class);
    }

    private ApiKey convertToEntity(ApiKeyDto apiKeyDto) {
        return modelMapper.map(apiKeyDto, ApiKey.class);
    }
}
