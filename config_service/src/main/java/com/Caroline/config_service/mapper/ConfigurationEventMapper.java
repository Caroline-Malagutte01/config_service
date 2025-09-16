package com.Caroline.config_service.mapper;

import com.Caroline.config_service.entity.ConfigurationEntity;
import com.Caroline.config_service.kafka.event.ConfigurationChangedEventDTO;

import java.time.LocalDateTime;


public class ConfigurationEventMapper {

    private ConfigurationChangedEventDTO buildEvent(ConfigurationEntity entity, String action) {
        // action deve ser exatamente "CREATED", "UPDATED" ou "DELETED"
        return new ConfigurationChangedEventDTO(
                entity.getId(),
                entity.getNamespace(),
                entity.getEnvironment(),
                entity.getKey(),
                entity.getValue(),
                action,
                LocalDateTime.now()
        );
    }
}
