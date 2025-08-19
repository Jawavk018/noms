package com.noms.service;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.noms.dto.NodeDto;
import com.noms.entity.Node;
import com.noms.repository.NodeRepository;

import java.math.BigDecimal; // Import BigDecimal
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.type.TypeReference;

@Service
@Transactional
public class NodeService {

    private final NodeRepository nodeRepository;
    private final ModelMapper modelMapper;

    private final ObjectMapper objectMapper = new ObjectMapper(); // Add this here

    
    public NodeService(NodeRepository nodeRepository, ModelMapper modelMapper) {
        this.nodeRepository = nodeRepository;
        this.modelMapper = modelMapper;
    }

    // CREATE
    public NodeDto createNode(NodeDto nodeDto) {
        Node node = convertToEntity(nodeDto);
        node.setId(null);
        node.setCreatedAt(LocalDateTime.now());
        node.setUpdatedAt(LocalDateTime.now());
        Node saved = nodeRepository.save(node);
        return convertToDto(saved);
    }

    public List<NodeDto> createNodes(List<NodeDto> nodeDtos) {
        List<Node> nodes = nodeDtos.stream()
                .map(this::convertToEntity)
                .peek(node -> {
                    node.setId(null);
                    node.setCreatedAt(LocalDateTime.now());
                    node.setUpdatedAt(LocalDateTime.now());
                })
                .collect(Collectors.toList());
        
        List<Node> savedNodes = nodeRepository.saveAll(nodes);
        return savedNodes.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    // READ
    public List<NodeDto> getAllNodes() {
        return nodeRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public Optional<NodeDto> getNodeById(UUID id) {
        return nodeRepository.findById(id).map(this::convertToDto);
    }

    public Optional<NodeDto> getNodeByCode(String code) {
        return nodeRepository.findByCode(code).map(this::convertToDto);
    }

    public List<NodeDto> searchNodesByName(String name) {
        return nodeRepository.findByNameContainingIgnoreCase(name).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public List<NodeDto> getNodesByLocation(BigDecimal minLat, BigDecimal maxLat, BigDecimal minLng, BigDecimal maxLng) {
        return nodeRepository.findByLocationLatBetweenAndLocationLngBetween(minLat, maxLat, minLng, maxLng).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    // UPDATE
    public Optional<NodeDto> updateNode(UUID id, NodeDto nodeDto) {
        return nodeRepository.findById(id)
                .map(existing -> {
                    existing.setName(nodeDto.getName());
                    existing.setCode(nodeDto.getCode());
                    existing.setLocationLat(nodeDto.getLocationLat());
                    existing.setLocationLng(nodeDto.getLocationLng());
                    existing.setAddress(nodeDto.getAddress());
                    existing.setContactInfo(nodeDto.getContactInfo());
                    existing.setUpdatedAt(LocalDateTime.now());
                    return convertToDto(nodeRepository.save(existing));
                });
    }

    public Optional<NodeDto> partialUpdateNode(UUID id, NodeDto nodeDto) {
        return nodeRepository.findById(id)
                .map(existing -> {
                    if (nodeDto.getName() != null) existing.setName(nodeDto.getName());
                    if (nodeDto.getCode() != null) existing.setCode(nodeDto.getCode());
                    if (nodeDto.getLocationLat() != null) existing.setLocationLat(nodeDto.getLocationLat());
                    if (nodeDto.getLocationLng() != null) existing.setLocationLng(nodeDto.getLocationLng());
                    if (nodeDto.getAddress() != null) existing.setAddress(nodeDto.getAddress());
                    if (nodeDto.getContactInfo() != null) existing.setContactInfo(nodeDto.getContactInfo());
                    existing.setUpdatedAt(LocalDateTime.now());
                    return convertToDto(nodeRepository.save(existing));
                });
    }

    // DELETE
    public void deleteNode(UUID id) {
        nodeRepository.deleteById(id);
    }

    public boolean deleteNodeByCode(String code) {
        return nodeRepository.findByCode(code)
                .map(node -> {
                    nodeRepository.delete(node);
                    return true;
                }).orElse(false);
    }

    public void deleteNodes(List<UUID> ids) {
        nodeRepository.deleteAllById(ids);
    }

    // UTILITY
    public boolean existsByCode(String code) {
        return nodeRepository.existsByCode(code);
    }

    public long getTotalNodeCount() {
        return nodeRepository.count();
    }

    public List<NodeDto> getNodesWithPagination(int page, int size) {
        List<Node> allNodes = nodeRepository.findAll();
        int start = page * size;
        int end = Math.min(start + size, allNodes.size());
        
        if (start >= allNodes.size()) {
            return List.of();
        }
        
        return allNodes.subList(start, end).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    private NodeDto convertToDto(Node node) {
        return modelMapper.map(node, NodeDto.class);
    }

    private Node convertToEntity(NodeDto nodeDto) {
        return modelMapper.map(nodeDto, Node.class);
    }
}
