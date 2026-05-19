package com.example.kafka_consumer.domain.port;

import com.example.kafka_consumer.domain.model.Order;

public interface OrderRepository {
    void save(Order order);
}
