package com.kafkaproducer.infrastructure.messaging;

import com.kafkaproducer.domain.model.Order;
import com.kafkaproducer.domain.port.OrderPublisher;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

@Component
public class KafkaOrderPublisher implements OrderPublisher {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final String topic;
    private final ObjectMapper objectMapper;

    public KafkaOrderPublisher(KafkaTemplate<String, String> kafkaTemplate,
                               @Value("${app.kafka.topic}") String topic,
                               ObjectMapper objectMapper) {
        this.kafkaTemplate = kafkaTemplate;
        this.topic = topic;
        this.objectMapper = objectMapper;
    }

    @Override
    public void publish(Order order) {
        try {
            String json = objectMapper.writeValueAsString(order);
            kafkaTemplate.send(topic, order.id(), json);
        } catch (Exception e) {
            throw new RuntimeException("Failed to serialize order", e);
        }
    }
}
