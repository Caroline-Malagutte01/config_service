package com.Caroline.config_service.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public record ConfigurationResponseDTO(
        UUID id,
        String namespace,
        String environment,
        String key,
        String value,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}
