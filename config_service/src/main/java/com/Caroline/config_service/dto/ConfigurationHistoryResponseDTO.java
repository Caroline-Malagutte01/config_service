package com.Caroline.config_service.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public record ConfigurationHistoryResponseDTO(
        UUID id,
        UUID configurationId,
        String key,
        String oldValue,
        String newValue,
        String changedBy,
        String operation,
        LocalDateTime timestamp
) {}
