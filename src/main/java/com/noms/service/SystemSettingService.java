package com.noms.service;

import com.noms.dto.SystemSettingDto;
import com.noms.entity.SystemSetting;
import com.noms.repository.SystemSettingRepository;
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
public class SystemSettingService {

    private final SystemSettingRepository systemSettingRepository;
    private final ModelMapper modelMapper;

    public SystemSettingService(SystemSettingRepository systemSettingRepository, ModelMapper modelMapper) {
        this.systemSettingRepository = systemSettingRepository;
        this.modelMapper = modelMapper;
    }

    /**
     * Create a new system setting.
     */
    public SystemSettingDto createSystemSetting(SystemSettingDto systemSettingDto) {
        SystemSetting systemSetting = modelMapper.map(systemSettingDto, SystemSetting.class);
        systemSetting.setId(null); // Ensure new entity
        systemSetting.setCreatedAt(LocalDateTime.now());
        systemSetting.setUpdatedAt(LocalDateTime.now());
        SystemSetting savedSetting = systemSettingRepository.save(systemSetting);
        return modelMapper.map(savedSetting, SystemSettingDto.class);
    }

    /**
     * Get all system settings.
     */
    public List<SystemSettingDto> getAllSystemSettings() {
        return systemSettingRepository.findAll().stream()
                .map(setting -> modelMapper.map(setting, SystemSettingDto.class))
                .collect(Collectors.toList());
    }

    /**
     * Get system setting by ID.
     */
    public Optional<SystemSettingDto> getSystemSettingById(UUID id) {
        return systemSettingRepository.findById(id)
                .map(setting -> modelMapper.map(setting, SystemSettingDto.class));
    }

    /**
     * Get system setting by setting key.
     */
    public Optional<SystemSettingDto> getSystemSettingByKey(String settingKey) {
        return systemSettingRepository.findBySettingKey(settingKey)
                .map(setting -> modelMapper.map(setting, SystemSettingDto.class));
    }

    /**
     * Update an existing system setting.
     */
    public Optional<SystemSettingDto> updateSystemSetting(UUID id, SystemSettingDto systemSettingDto) {
        return systemSettingRepository.findById(id)
                .map(existingSetting -> {
                    existingSetting.setSettingKey(systemSettingDto.getSettingKey());
                    existingSetting.setSettingValue(systemSettingDto.getSettingValue());
                    existingSetting.setDataType(systemSettingDto.getDataType());
                    existingSetting.setDescription(systemSettingDto.getDescription());
                    existingSetting.setUpdatedAt(LocalDateTime.now());
                    SystemSetting updatedSetting = systemSettingRepository.save(existingSetting);
                    return modelMapper.map(updatedSetting, SystemSettingDto.class);
                });
    }

    /**
     * Partially update an existing system setting.
     */
    public Optional<SystemSettingDto> partialUpdateSystemSetting(UUID id, SystemSettingDto systemSettingDto) {
        return systemSettingRepository.findById(id)
                .map(existingSetting -> {
                    if (systemSettingDto.getSettingKey() != null) {
                        existingSetting.setSettingKey(systemSettingDto.getSettingKey());
                    }
                    if (systemSettingDto.getSettingValue() != null) {
                        existingSetting.setSettingValue(systemSettingDto.getSettingValue());
                    }
                    if (systemSettingDto.getDataType() != null) {
                        existingSetting.setDataType(systemSettingDto.getDataType());
                    }
                    if (systemSettingDto.getDescription() != null) {
                        existingSetting.setDescription(systemSettingDto.getDescription());
                    }
                    existingSetting.setUpdatedAt(LocalDateTime.now());
                    SystemSetting updatedSetting = systemSettingRepository.save(existingSetting);
                    return modelMapper.map(updatedSetting, SystemSettingDto.class);
                });
    }

    /**
     * Delete a system setting by ID.
     */
    public boolean deleteSystemSetting(UUID id) {
        if (systemSettingRepository.existsById(id)) {
            systemSettingRepository.deleteById(id);
            return true;
        }
        return false;
    }

    /**
     * Check if a system setting exists by key.
     */
    public boolean existsBySettingKey(String settingKey) {
        return systemSettingRepository.existsBySettingKey(settingKey);
    }
}
