package com.Caroline.config_service.kafka;

import com.Caroline.config_service.kafka.event.ConfigurationChangedEventDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class KafkaProducerService {

    private static final String TOPIC = "config-updates";
    private final KafkaTemplate<String, ConfigurationChangedEventDTO> kafkaTemplate;

    public void publish(ConfigurationChangedEventDTO event) {
        kafkaTemplate.send(TOPIC, event.namespace() + "-" + event.environment(), event);
        log.info("Evento Kafka enviado: {}", event);
    }
}
