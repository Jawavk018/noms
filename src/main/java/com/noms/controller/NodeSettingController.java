package com.noms.controller;

import com.noms.dto.NodeSettingDto;
import com.noms.service.NodeSettingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/node-settings")
@Tag(name = "Node Settings Management", description = "API for managing node-specific configurations")
public class NodeSettingController {

    private final NodeSettingService nodeSettingService;

    public NodeSettingController(NodeSettingService nodeSettingService) {
        this.nodeSettingService = nodeSettingService;
    }

    @Operation(summary = "Create a new node setting", responses = {
            @ApiResponse(responseCode = "201", description = "Node setting created successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = NodeSettingDto.class))),
            @ApiResponse(responseCode = "400", description = "Invalid input")
    })
    @PostMapping
    public ResponseEntity<NodeSettingDto> createNodeSetting(@Valid @RequestBody NodeSettingDto nodeSettingDto) {
        NodeSettingDto createdSetting = nodeSettingService.createNodeSetting(nodeSettingDto);
        return new ResponseEntity<>(createdSetting, HttpStatus.CREATED);
    }

    @Operation(summary = "Get all node settings", responses = {
            @ApiResponse(responseCode = "200", description = "List of all node settings",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = NodeSettingDto.class)))
    })
    @GetMapping
    public ResponseEntity<List<NodeSettingDto>> getAllNodeSettings() {
        List<NodeSettingDto> settings = nodeSettingService.getAllNodeSettings();
        return ResponseEntity.ok(settings);
    }

    @Operation(summary = "Get node setting by ID", responses = {
            @ApiResponse(responseCode = "200", description = "Node setting found",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = NodeSettingDto.class))),
            @ApiResponse(responseCode = "404", description = "Node setting not found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<NodeSettingDto> getNodeSettingById(
            @Parameter(description = "ID of the node setting to retrieve", required = true) @PathVariable UUID id) {
        return nodeSettingService.getNodeSettingById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Operation(summary = "Get node setting by node ID and key", responses = {
            @ApiResponse(responseCode = "200", description = "Node setting found",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = NodeSettingDto.class))),
            @ApiResponse(responseCode = "404", description = "Node setting not found")
    })
    @GetMapping("/by-node/{nodeId}/key/{settingKey}")
    public ResponseEntity<NodeSettingDto> getNodeSettingByNodeIdAndKey(
            @Parameter(description = "ID of the node", required = true) @PathVariable UUID nodeId,
            @Parameter(description = "Key of the setting", required = true) @PathVariable String settingKey) {
        return nodeSettingService.getNodeSettingByNodeIdAndKey(nodeId, settingKey)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Operation(summary = "Get all settings for a specific node", responses = {
            @ApiResponse(responseCode = "200", description = "List of settings for the specified node",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = NodeSettingDto.class)))
    })
    @GetMapping("/by-node/{nodeId}")
    public ResponseEntity<List<NodeSettingDto>> getSettingsByNodeId(
            @Parameter(description = "ID of the node to retrieve settings for", required = true) @PathVariable UUID nodeId) {
        List<NodeSettingDto> settings = nodeSettingService.getSettingsByNodeId(nodeId);
        return ResponseEntity.ok(settings);
    }

    @Operation(summary = "Update an existing node setting", responses = {
            @ApiResponse(responseCode = "200", description = "Node setting updated successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = NodeSettingDto.class))),
            @ApiResponse(responseCode = "404", description = "Node setting not found"),
            @ApiResponse(responseCode = "400", description = "Invalid input")
    })
    @PutMapping("/{id}")
    public ResponseEntity<NodeSettingDto> updateNodeSetting(
            @Parameter(description = "ID of the node setting to update", required = true) @PathVariable UUID id,
            @Valid @RequestBody NodeSettingDto nodeSettingDto) {
        return nodeSettingService.updateNodeSetting(id, nodeSettingDto)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Operation(summary = "Partially update an existing node setting", responses = {
            @ApiResponse(responseCode = "200", description = "Node setting partially updated successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = NodeSettingDto.class))),
            @ApiResponse(responseCode = "404", description = "Node setting not found"),
            @ApiResponse(responseCode = "400", description = "Invalid input")
    })
    @PatchMapping("/{id}")
    public ResponseEntity<NodeSettingDto> partialUpdateNodeSetting(
            @Parameter(description = "ID of the node setting to partially update", required = true) @PathVariable UUID id,
            @RequestBody NodeSettingDto nodeSettingDto) {
        return nodeSettingService.partialUpdateNodeSetting(id, nodeSettingDto)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Operation(summary = "Delete a node setting by ID", responses = {
            @ApiResponse(responseCode = "204", description = "Node setting deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Node setting not found")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteNodeSetting(
            @Parameter(description = "ID of the node setting to delete", required = true) @PathVariable UUID id) {
        if (nodeSettingService.deleteNodeSetting(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
