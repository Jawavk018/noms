package com.noms.repository;

import com.noms.entity.NodeSetting;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface NodeSettingRepository extends JpaRepository<NodeSetting, UUID> {
    Optional<NodeSetting> findByNodeIdAndSettingKey(UUID nodeId, String settingKey);
    List<NodeSetting> findByNodeId(UUID nodeId);
    boolean existsByNodeIdAndSettingKey(UUID nodeId, String settingKey);
}
