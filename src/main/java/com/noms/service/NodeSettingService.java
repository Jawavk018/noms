package com.noms.service;

import com.noms.dto.NodeSettingDto;
import com.noms.entity.NodeSetting;
import com.noms.repository.NodeSettingRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
public class NodeSettingService {

    private final NodeSettingRepository nodeSettingRepository;
    private final ModelMapper modelMapper;

    public NodeSettingService(NodeSettingRepository nodeSettingRepository, ModelMapper modelMapper) {
        this.nodeSettingRepository = nodeSettingRepository;
        this.modelMapper = modelMapper;
    }

    /**
     * Create a new node setting.
     */
    public NodeSettingDto createNodeSetting(NodeSettingDto nodeSettingDto) {
        NodeSetting nodeSetting = modelMapper.map(nodeSettingDto, NodeSetting.class);
        nodeSetting.setId(null); // Ensure new entity
        nodeSetting.setCreatedAt(LocalDateTime.now());
        nodeSetting.setUpdatedAt(LocalDateTime.now());
        NodeSetting savedSetting = nodeSettingRepository.save(nodeSetting);
        return modelMapper.map(savedSetting, NodeSettingDto.class);
    }

    /**
     * Get all node settings.
     */
    public List<NodeSettingDto> getAllNodeSettings() {
        return nodeSettingRepository.findAll().stream()
                .map(setting -> modelMapper.map(setting, NodeSettingDto.class))
                .collect(Collectors.toList());
    }

    /**
     * Get node setting by ID.
     */
    public Optional<NodeSettingDto> getNodeSettingById(UUID id) {
        return nodeSettingRepository.findById(id)
                .map(setting -> modelMapper.map(setting, NodeSettingDto.class));
    }

    /**
     * Get node setting by node ID and setting key.
     */
    public Optional<NodeSettingDto> getNodeSettingByNodeIdAndKey(UUID nodeId, String settingKey) {
        return nodeSettingRepository.findByNodeIdAndSettingKey(nodeId, settingKey)
                .map(setting -> modelMapper.map(setting, NodeSettingDto.class));
    }

    /**
     * Get all settings for a specific node.
     */
    public List<NodeSettingDto> getSettingsByNodeId(UUID nodeId) {
        return nodeSettingRepository.findByNodeId(nodeId).stream()
                .map(setting -> modelMapper.map(setting, NodeSettingDto.class))
                .collect(Collectors.toList());
    }

    /**
     * Update an existing node setting.
     */
    public Optional<NodeSettingDto> updateNodeSetting(UUID id, NodeSettingDto nodeSettingDto) {
        return nodeSettingRepository.findById(id)
                .map(existingSetting -> {
                    existingSetting.setNodeId(nodeSettingDto.getNodeId());
                    existingSetting.setSettingKey(nodeSettingDto.getSettingKey());
                    existingSetting.setSettingValue(nodeSettingDto.getSettingValue());
                    existingSetting.setDataType(nodeSettingDto.getDataType());
                    existingSetting.setDescription(nodeSettingDto.getDescription());
                    existingSetting.setUpdatedAt(LocalDateTime.now());
                    NodeSetting updatedSetting = nodeSettingRepository.save(existingSetting);
                    return modelMapper.map(updatedSetting, NodeSettingDto.class);
                });
    }

    /**
     * Partially update an existing node setting.
     */
    public Optional<NodeSettingDto> partialUpdateNodeSetting(UUID id, NodeSettingDto nodeSettingDto) {
        return nodeSettingRepository.findById(id)
                .map(existingSetting -> {
                    if (nodeSettingDto.getNodeId() != null) {
                        existingSetting.setNodeId(nodeSettingDto.getNodeId());
                    }
                    if (nodeSettingDto.getSettingKey() != null) {
                        existingSetting.setSettingKey(nodeSettingDto.getSettingKey());
                    }
                    if (nodeSettingDto.getSettingValue() != null) {
                        existingSetting.setSettingValue(nodeSettingDto.getSettingValue());
                    }
                    if (nodeSettingDto.getDataType() != null) {
                        existingSetting.setDataType(nodeSettingDto.getDataType());
                    }
                    if (nodeSettingDto.getDescription() != null) {
                        existingSetting.setDescription(nodeSettingDto.getDescription());
                    }
                    existingSetting.setUpdatedAt(LocalDateTime.now());
                    NodeSetting updatedSetting = nodeSettingRepository.save(existingSetting);
                    return modelMapper.map(updatedSetting, NodeSettingDto.class);
                });
    }

    /**
     * Delete a node setting by ID.
     */
    public boolean deleteNodeSetting(UUID id) {
        if (nodeSettingRepository.existsById(id)) {
            nodeSettingRepository.deleteById(id);
            return true;
        }
        return false;
    }

    /**
     * Check if a node setting exists by node ID and key.
     */
    public boolean existsByNodeIdAndSettingKey(UUID nodeId, String settingKey) {
        return nodeSettingRepository.existsByNodeIdAndSettingKey(nodeId, settingKey);
    }
}
