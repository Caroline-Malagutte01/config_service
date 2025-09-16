package com.Caroline.config_service.service;

import com.Caroline.config_service.dto.ConfigurationRequestDTO;
import com.Caroline.config_service.dto.ConfigurationResponseDTO;
import com.Caroline.config_service.dto.ConfigurationHistoryResponseDTO;
import com.Caroline.config_service.entity.ConfigurationEntity;
import com.Caroline.config_service.entity.ConfigurationHistoryEntity;
import com.Caroline.config_service.exception.ConfigurationNotFoundException;
import com.Caroline.config_service.kafka.KafkaProducerService;
import com.Caroline.config_service.kafka.event.ConfigurationChangedEventDTO;
import com.Caroline.config_service.mapper.ConfigurationMapper;
import com.Caroline.config_service.mapper.ConfigurationHistoryMapper;
import com.Caroline.config_service.repository.ConfigurationRepository;
import com.Caroline.config_service.repository.ConfigurationHistoryRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class ConfigurationService {

    private final ConfigurationRepository repository;
    private final ConfigurationHistoryRepository historyRepository;
    private final KafkaProducerService kafkaProducer;

    @Transactional
    public void create(ConfigurationRequestDTO dto, String changedBy) {
        ConfigurationEntity entity = ConfigurationMapper.toEntity(dto);
        ConfigurationEntity saved = repository.save(entity);

        // histórico
        ConfigurationHistoryEntity history = ConfigurationHistoryMapper.toHistoryEntity(
                saved, null, saved.getValue(), changedBy, "CREATE"
        );
        historyRepository.save(history);

        kafkaProducer.publish(buildEvent(saved, "CREATED"));
        log.info("Configuração criada com ID: {}", saved.getId());
    }

    @Transactional
    public void update(UUID id, ConfigurationRequestDTO dto, String changedBy) {
        ConfigurationEntity entity = repository.findById(id)
                .orElseThrow(() -> new ConfigurationNotFoundException("Configuração com ID " + id + " não encontrada"));

        String oldValue = entity.getValue();

        ConfigurationMapper.updateEntityFromDto(entity, dto);
        ConfigurationEntity updated = repository.save(entity);

        // histórico
        ConfigurationHistoryEntity history = ConfigurationHistoryMapper.toHistoryEntity(
                updated, oldValue, updated.getValue(), changedBy, "UPDATE"
        );
        historyRepository.save(history);

        kafkaProducer.publish(buildEvent(updated, "UPDATED"));
        log.info("Configuração atualizada com ID: {}", updated.getId());
    }

    @Transactional
    public void delete(UUID id, String changedBy) {
        ConfigurationEntity entity = repository.findById(id)
                .orElseThrow(() -> new ConfigurationNotFoundException("Configuração com ID " + id + " não encontrada"));

        repository.delete(entity);

        // histórico
        ConfigurationHistoryEntity history = ConfigurationHistoryMapper.toHistoryEntity(
                entity, entity.getValue(), null, changedBy, "DELETE"
        );
        historyRepository.save(history);

        kafkaProducer.publish(buildEvent(entity, "DELETED"));
        log.info("Configuração deletada com ID: {}", entity.getId());
    }

    public ConfigurationResponseDTO findById(UUID id) {
        return repository.findById(id)
                .map(ConfigurationMapper::toResponseDTO)
                .orElseThrow(() -> new ConfigurationNotFoundException("Configuração com ID " + id + " não encontrada"));
    }

    public Page<ConfigurationResponseDTO> findAll(int page) {
        Pageable pageable = PageRequest.of(page, 10, Sort.by("createdAt").descending());
        return repository.findAll(pageable)
                .map(ConfigurationMapper::toResponseDTO);
    }

    public Page<ConfigurationResponseDTO> findByNamespaceAndEnvironment(String namespace, String environment, int page) {
        Pageable pageable = PageRequest.of(page, 10, Sort.by("createdAt").descending());
        return repository.findByNamespaceAndEnvironment(namespace, environment, pageable)
                .map(ConfigurationMapper::toResponseDTO);
    }

    public List<ConfigurationHistoryResponseDTO> findHistory(UUID configurationId) {
        return historyRepository.findByConfigurationId(configurationId)
                .stream()
                .map(ConfigurationHistoryMapper::toResponseDTO)
                .toList();
    }

    private ConfigurationChangedEventDTO buildEvent(ConfigurationEntity entity, String action) {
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
