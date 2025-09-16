package com.Caroline.config_service.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
@Entity
@Table(name = "config_entries",
        uniqueConstraints = {@UniqueConstraint(columnNames = {"namespace","environment","config_key"})})
public class ConfigurationEntity {

    @Id
    @GeneratedValue
    private UUID id;

    @NotBlank
    @Column(nullable = false)
    private String namespace;

    @NotBlank
    @Column(nullable = false)
    private String environment;

    @NotBlank
    @Column(name = "config_key", nullable = false)
    private String key;

    @NotNull
    @Column(nullable = false)
    private String value;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

}