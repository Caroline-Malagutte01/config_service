package com.Caroline.config_service.mapper;


import com.Caroline.config_service.dto.ConfigurationHistoryResponseDTO;
import com.Caroline.config_service.entity.ConfigurationEntity;
import com.Caroline.config_service.entity.ConfigurationHistoryEntity;

import java.time.LocalDateTime;

public class ConfigurationHistoryMapper {

    public static ConfigurationHistoryEntity toHistoryEntity(
            ConfigurationEntity entity,
            String oldValue,
            String newValue,
            String changedBy,
            String operation
    ) {
        return ConfigurationHistoryEntity.builder()
                .configurationId(entity.getId())
                .key(entity.getKey())
                .oldValue(oldValue)
                .newValue(newValue)
                .changedBy(changedBy)
                .operation(operation)
                .timestamp(LocalDateTime.now())
                .build();
    }

    public static ConfigurationHistoryResponseDTO toResponseDTO(ConfigurationHistoryEntity entity) {
        return new ConfigurationHistoryResponseDTO(
                entity.getId(),
                entity.getConfigurationId(),
                entity.getKey(),
                entity.getOldValue(),
                entity.getNewValue(),
                entity.getChangedBy(),
                entity.getOperation(),
                entity.getTimestamp()
        );
    }
}
