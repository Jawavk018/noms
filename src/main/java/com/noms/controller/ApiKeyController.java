package com.noms.controller;

import com.noms.dto.ApiKeyDto;
import com.noms.service.ApiKeyService;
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
@RequestMapping("/api-keys")
@Tag(name = "API Keys Controller", description = "APIs for API key management")
@Validated
public class ApiKeyController {

    private final ApiKeyService apiKeyService;

    public ApiKeyController(ApiKeyService apiKeyService) {
        this.apiKeyService = apiKeyService;
    }

    // CREATE Operations
    @PostMapping
    @Operation(summary = "Create a new API key", description = "Creates a new API key in the system")
    public ResponseEntity<ApiKeyDto> createApiKey(@Valid @RequestBody ApiKeyDto apiKeyDto) {
        ApiKeyDto createdApiKey = apiKeyService.createApiKey(apiKeyDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdApiKey);
    }

    // READ Operations
    @GetMapping
    @Operation(summary = "Get all API keys", description = "Retrieves all API keys from the system")
    public ResponseEntity<List<ApiKeyDto>> getAllApiKeys() {
        List<ApiKeyDto> apiKeys = apiKeyService.getAllApiKeys();
        return ResponseEntity.ok(apiKeys);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get API key by ID", description = "Retrieves an API key by its ID")
    public ResponseEntity<ApiKeyDto> getApiKeyById(@Parameter(description = "API Key ID") @PathVariable UUID id) {
        Optional<ApiKeyDto> apiKey = apiKeyService.getApiKeyById(id);
        return apiKey.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/node/{nodeId}")
    @Operation(summary = "Get API keys by node ID", description = "Retrieves all API keys for a specific node")
    public ResponseEntity<List<ApiKeyDto>> getApiKeysByNodeId(@Parameter(description = "Node ID") @PathVariable UUID nodeId) {
        List<ApiKeyDto> apiKeys = apiKeyService.getApiKeysByNodeId(nodeId);
        return ResponseEntity.ok(apiKeys);
    }

    @GetMapping("/created-by/{createdBy}")
    @Operation(summary = "Get API keys by creator", description = "Retrieves all API keys created by a specific user")
    public ResponseEntity<List<ApiKeyDto>> getApiKeysByCreatedBy(@Parameter(description = "Creator user ID") @PathVariable UUID createdBy) {
        List<ApiKeyDto> apiKeys = apiKeyService.getApiKeysByCreatedBy(createdBy);
        return ResponseEntity.ok(apiKeys);
    }

    @GetMapping("/active")
    @Operation(summary = "Get active API keys", description = "Retrieves all active API keys")
    public ResponseEntity<List<ApiKeyDto>> getActiveApiKeys() {
        List<ApiKeyDto> apiKeys = apiKeyService.getActiveApiKeys();
        return ResponseEntity.ok(apiKeys);
    }

    @GetMapping("/expired")
    @Operation(summary = "Get expired API keys", description = "Retrieves all expired API keys")
    public ResponseEntity<List<ApiKeyDto>> getExpiredApiKeys() {
        List<ApiKeyDto> apiKeys = apiKeyService.getExpiredApiKeys();
        return ResponseEntity.ok(apiKeys);
    }

    // UPDATE Operations
    @PutMapping("/{id}")
    @Operation(summary = "Update API key", description = "Updates an API key completely")
    public ResponseEntity<ApiKeyDto> updateApiKey(@Parameter(description = "API Key ID") @PathVariable UUID id,
                                                @Valid @RequestBody ApiKeyDto apiKeyDto) {
        Optional<ApiKeyDto> updatedApiKey = apiKeyService.updateApiKey(id, apiKeyDto);
        return updatedApiKey.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}/last-used")
    @Operation(summary = "Update last used timestamp", description = "Updates the last used timestamp of an API key")
    public ResponseEntity<Void> updateLastUsed(@Parameter(description = "API Key ID") @PathVariable UUID id) {
        boolean updated = apiKeyService.updateLastUsed(id);
        return updated ? ResponseEntity.ok().build() : ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}/activate")
    @Operation(summary = "Activate API key", description = "Activates an API key")
    public ResponseEntity<Void> activateApiKey(@Parameter(description = "API Key ID") @PathVariable UUID id) {
        boolean activated = apiKeyService.activateApiKey(id);
        return activated ? ResponseEntity.ok().build() : ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}/deactivate")
    @Operation(summary = "Deactivate API key", description = "Deactivates an API key")
    public ResponseEntity<Void> deactivateApiKey(@Parameter(description = "API Key ID") @PathVariable UUID id) {
        boolean deactivated = apiKeyService.deactivateApiKey(id);
        return deactivated ? ResponseEntity.ok().build() : ResponseEntity.notFound().build();
    }

    // DELETE Operations
    @DeleteMapping("/{id}")
    @Operation(summary = "Delete API key", description = "Deletes an API key from the system")
    public ResponseEntity<Void> deleteApiKey(@Parameter(description = "API Key ID") @PathVariable UUID id) {
        apiKeyService.deleteApiKey(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/expired")
    @Operation(summary = "Delete expired API keys", description = "Deletes all expired API keys")
    public ResponseEntity<Void> deleteExpiredApiKeys() {
        apiKeyService.deleteExpiredApiKeys();
        return ResponseEntity.noContent().build();
    }

    // UTILITY Operations
    @GetMapping("/validate/{keyHash}")
    @Operation(summary = "Validate API key", description = "Checks if an API key is valid")
    public ResponseEntity<Boolean> isApiKeyValid(@Parameter(description = "API key hash") @PathVariable String keyHash) {
        boolean valid = apiKeyService.isApiKeyValid(keyHash);
        return ResponseEntity.ok(valid);
    }

    @GetMapping("/count/active")
    @Operation(summary = "Get active API key count", description = "Returns the number of active API keys")
    public ResponseEntity<Long> getActiveApiKeyCount() {
        long count = apiKeyService.getActiveApiKeyCount();
        return ResponseEntity.ok(count);
    }
}
