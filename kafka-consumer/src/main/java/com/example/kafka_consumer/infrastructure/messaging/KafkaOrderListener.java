package com.example.kafka_consumer.infrastructure.messaging;

import com.example.kafka_consumer.application.service.OrderConsumerService;
import com.example.kafka_consumer.domain.model.Order;
import tools.jackson.databind.ObjectMapper;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class KafkaOrderListener {

    private final OrderConsumerService orderConsumerService;
    private final ObjectMapper objectMapper;

    public KafkaOrderListener(OrderConsumerService orderConsumerService, ObjectMapper objectMapper) {
        this.orderConsumerService = orderConsumerService;
        this.objectMapper = objectMapper;
    }

    @KafkaListener(topics = "${app.kafka.topic}")
    public void onMessage(String message) throws IOException {
        Order order = objectMapper.readValue(message, Order.class);
        orderConsumerService.process(order);
    }
}
