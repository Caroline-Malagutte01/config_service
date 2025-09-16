package com.Caroline.config_service.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ConfigurationRequestDTO(
        @NotBlank(message = "O namespace é obrigatório")
        String namespace,

        @NotBlank(message = "O environment é obrigatório")
        String environment,

        @NotBlank(message = "A chave (key) é obrigatória")
        String key,

        @NotNull(message = "O valor (value) é obrigatório")
        String value
) {}

