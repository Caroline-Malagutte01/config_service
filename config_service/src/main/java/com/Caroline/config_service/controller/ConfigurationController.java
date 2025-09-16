package com.Caroline.config_service.controller;

import com.Caroline.config_service.dto.ConfigurationRequestDTO;
import com.Caroline.config_service.dto.ConfigurationResponseDTO;
import com.Caroline.config_service.dto.ConfigurationHistoryResponseDTO;
import com.Caroline.config_service.service.ConfigurationService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/configurations")
public class ConfigurationController {

    private final ConfigurationService configurationService;

    public ConfigurationController(ConfigurationService configurationService) {
        this.configurationService = configurationService;
    }

    @PostMapping
    public ResponseEntity<Void> create(@Valid @RequestBody ConfigurationRequestDTO requestDTO) {
        configurationService.create(requestDTO, "system"); // depois troca para usuário logado
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> update(
            @PathVariable UUID id,
            @Valid @RequestBody ConfigurationRequestDTO requestDTO) {
        configurationService.update(id, requestDTO, "system");
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        configurationService.delete(id, "system");
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ConfigurationResponseDTO> findById(@PathVariable UUID id) {
        ConfigurationResponseDTO responseDTO = configurationService.findById(id);
        return ResponseEntity.ok(responseDTO);
    }

    @GetMapping
    public Page<ConfigurationResponseDTO> findAll(@RequestParam(defaultValue = "0") @Min(0) int page) {
        return configurationService.findAll(page);
    }

    @GetMapping("/search")
    public Page<ConfigurationResponseDTO> findByNamespaceAndEnvironment(
            @RequestParam String namespace,
            @RequestParam String environment,
            @RequestParam(defaultValue = "0") @Min(0) int page
    ) {
        return configurationService.findByNamespaceAndEnvironment(namespace, environment, page);
    }

    @GetMapping("/{id}/history")
    public ResponseEntity<List<ConfigurationHistoryResponseDTO>> getHistory(@PathVariable UUID id) {
        return ResponseEntity.ok(configurationService.findHistory(id));
    }
}
