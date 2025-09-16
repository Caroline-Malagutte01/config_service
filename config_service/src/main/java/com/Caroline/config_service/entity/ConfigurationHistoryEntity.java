package com.Caroline.config_service.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "configuration_history")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ConfigurationHistoryEntity {

    @Id
    @GeneratedValue
    private UUID id;

    @Column(nullable = false)
    private UUID configurationId;

    @Column(nullable = false)
    private String key;

    @Column(columnDefinition = "TEXT")
    private String oldValue;

    @Column(columnDefinition = "TEXT")
    private String newValue;

    @Column(nullable = false)
    private String changedBy;

    @Column(nullable = false)
    private String operation; // "CREATED", "UPDATED", "DELETED"

    @Column(nullable = false)
    private LocalDateTime timestamp;
}
