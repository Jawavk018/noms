package com.noms.controller;

import com.noms.dto.NodeDto;
import com.noms.service.NodeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/nodes")
@Tag(name = "Nodes Controller", description = "APIs for node management")
@Validated
public class NodeController {

    private final NodeService nodeService;

    public NodeController(NodeService nodeService) {
        this.nodeService = nodeService;
    }

    // CREATE Operations
    @PostMapping
    @Operation(summary = "Create a new node", description = "Creates a new node in the system")
    public ResponseEntity<NodeDto> createNode(@Valid @RequestBody NodeDto nodeDto) {
        NodeDto createdNode = nodeService.createNode(nodeDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdNode);
    }

    @PostMapping("/batch")
    @Operation(summary = "Create multiple nodes", description = "Creates multiple nodes in batch")
    public ResponseEntity<List<NodeDto>> createNodes(@Valid @RequestBody List<NodeDto> nodeDtos) {
        List<NodeDto> createdNodes = nodeService.createNodes(nodeDtos);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdNodes);
    }

    // READ Operations
    @GetMapping
    @Operation(summary = "Get all nodes", description = "Retrieves all nodes from the system")
    public ResponseEntity<List<NodeDto>> getAllNodes() {
        List<NodeDto> nodes = nodeService.getAllNodes();
        return ResponseEntity.ok(nodes);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get node by ID", description = "Retrieves a node by its ID")
    public ResponseEntity<NodeDto> getNodeById(@Parameter(description = "Node ID") @PathVariable UUID id) {
        Optional<NodeDto> node = nodeService.getNodeById(id);
        return node.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/code/{code}")
    @Operation(summary = "Get node by code", description = "Retrieves a node by its code")
    public ResponseEntity<NodeDto> getNodeByCode(@Parameter(description = "Node code") @PathVariable String code) {
        Optional<NodeDto> node = nodeService.getNodeByCode(code);
        return node.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/search")
    @Operation(summary = "Search nodes by name", description = "Searches nodes by name")
    public ResponseEntity<List<NodeDto>> searchNodesByName(@Parameter(description = "Search term") @RequestParam String name) {
        List<NodeDto> nodes = nodeService.searchNodesByName(name);
        return ResponseEntity.ok(nodes);
    }

    @GetMapping("/location")
    @Operation(summary = "Get nodes by location range", description = "Retrieves nodes within a geographic area")
    public ResponseEntity<List<NodeDto>> getNodesByLocation(
            @Parameter(description = "Minimum latitude") @RequestParam BigDecimal minLat,
            @Parameter(description = "Maximum latitude") @RequestParam BigDecimal maxLat,
            @Parameter(description = "Minimum longitude") @RequestParam BigDecimal minLng,
            @Parameter(description = "Maximum longitude") @RequestParam BigDecimal maxLng) {
        List<NodeDto> nodes = nodeService.getNodesByLocation(minLat, maxLat, minLng, maxLng);
        return ResponseEntity.ok(nodes);
    }

    // UPDATE Operations
    @PutMapping("/{id}")
    @Operation(summary = "Update node", description = "Updates a node completely")
    public ResponseEntity<NodeDto> updateNode(@Parameter(description = "Node ID") @PathVariable UUID id,
                                            @Valid @RequestBody NodeDto nodeDto) {
        Optional<NodeDto> updatedNode = nodeService.updateNode(id, nodeDto);
        return updatedNode.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PatchMapping("/{id}")
    @Operation(summary = "Partially update node", description = "Updates only specified node fields")
    public ResponseEntity<NodeDto> partialUpdateNode(@Parameter(description = "Node ID") @PathVariable UUID id,
                                                    @RequestBody NodeDto nodeDto) {
        Optional<NodeDto> updatedNode = nodeService.partialUpdateNode(id, nodeDto);
        return updatedNode.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE Operations
    @DeleteMapping("/{id}")
    @Operation(summary = "Delete node", description = "Deletes a node from the system")
    public ResponseEntity<Void> deleteNode(@Parameter(description = "Node ID") @PathVariable UUID id) {
        nodeService.deleteNode(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/code/{code}")
    @Operation(summary = "Delete node by code", description = "Deletes a node by its code")
    public ResponseEntity<Void> deleteNodeByCode(@Parameter(description = "Node code") @PathVariable String code) {
        boolean deleted = nodeService.deleteNodeByCode(code);
        return deleted ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

    // UTILITY Operations
    @GetMapping("/count")
    @Operation(summary = "Get total node count", description = "Returns the total number of nodes")
    public ResponseEntity<Long> getTotalNodeCount() {
        long count = nodeService.getTotalNodeCount();
        return ResponseEntity.ok(count);
    }

    @GetMapping("/exists/code/{code}")
    @Operation(summary = "Check if node code exists", description = "Checks if a node code already exists")
    public ResponseEntity<Boolean> existsByCode(@Parameter(description = "Node code") @PathVariable String code) {
        boolean exists = nodeService.existsByCode(code);
        return ResponseEntity.ok(exists);
    }
}
