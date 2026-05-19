package com.example.kafka_consumer.infrastructure.messaging;

import com.example.kafka_consumer.application.service.OrderConsumerService;
import com.example.kafka_consumer.domain.model.Order;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class KafkaOrderListener {

    private final OrderConsumerService orderConsumerService;

    public KafkaOrderListener(OrderConsumerService orderConsumerService) {
        this.orderConsumerService = orderConsumerService;
    }

    @KafkaListener(topics = "${app.kafka.topic}")
    public void onMessage(Order order) {
        orderConsumerService.process(order);
    }
}
