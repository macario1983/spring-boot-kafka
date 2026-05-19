package com.kafkaproducer.infrastructure.messaging;

import com.kafkaproducer.domain.model.Order;
import com.kafkaproducer.domain.port.OrderPublisher;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class KafkaOrderPublisher implements OrderPublisher {

    private final KafkaTemplate<String, Order> kafkaTemplate;
    private final String topic;

    public KafkaOrderPublisher(KafkaTemplate<String, Order> kafkaTemplate,
                               @Value("${app.kafka.topic}") String topic) {
        this.kafkaTemplate = kafkaTemplate;
        this.topic = topic;
    }

    @Override
    public void publish(Order order) {
        kafkaTemplate.send(topic, order.id(), order);
    }
}
