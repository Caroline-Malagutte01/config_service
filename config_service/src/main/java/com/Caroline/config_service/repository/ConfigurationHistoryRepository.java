package com.Caroline.config_service.repository;

import com.Caroline.config_service.entity.ConfigurationHistoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ConfigurationHistoryRepository extends JpaRepository<ConfigurationHistoryEntity, UUID> {
    List<ConfigurationHistoryEntity> findByConfigurationId(UUID configurationId);
}
