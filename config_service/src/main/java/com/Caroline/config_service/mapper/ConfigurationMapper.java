package com.Caroline.config_service.mapper;

import com.Caroline.config_service.dto.ConfigurationRequestDTO;
import com.Caroline.config_service.dto.ConfigurationResponseDTO;
import com.Caroline.config_service.entity.ConfigurationEntity;

import java.time.LocalDateTime;

public class ConfigurationMapper {

    public static ConfigurationEntity toEntity(ConfigurationRequestDTO dto) {
        return ConfigurationEntity.builder()
                .namespace(dto.namespace())
                .environment(dto.environment())
                .key(dto.key())
                .value(dto.value())
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();
    }

    public static ConfigurationResponseDTO toResponseDTO(ConfigurationEntity entity) {
        return new ConfigurationResponseDTO(
                entity.getId(),
                entity.getNamespace(),
                entity.getEnvironment(),
                entity.getKey(),
                entity.getValue(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }

    public static void updateEntityFromDto(ConfigurationEntity entity, ConfigurationRequestDTO dto) {
        entity.setNamespace(dto.namespace());
        entity.setEnvironment(dto.environment());
        entity.setKey(dto.key());
        entity.setValue(dto.value());
        entity.setUpdatedAt(LocalDateTime.now());
    }
}
