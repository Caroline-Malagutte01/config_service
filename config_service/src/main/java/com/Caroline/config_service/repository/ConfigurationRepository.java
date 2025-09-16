package com.Caroline.config_service.repository;

import com.Caroline.config_service.entity.ConfigurationEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ConfigurationRepository extends JpaRepository<ConfigurationEntity, UUID> {

    Page<ConfigurationEntity> findByNamespaceAndEnvironment(String namespace, String environment, Pageable pageable);
}
