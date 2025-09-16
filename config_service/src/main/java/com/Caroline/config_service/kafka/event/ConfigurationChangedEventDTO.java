package com.Caroline.config_service.kafka.event;

import java.time.LocalDateTime;
import java.util.UUID;

public record ConfigurationChangedEventDTO(
        UUID id,
        String namespace,
        String environment,
        String key,
        String value,
        String action, // "CREATED", "UPDATED", "DELETED"
        LocalDateTime timestamp
) {}
