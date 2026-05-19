package com.kafkaproducer.domain.port;

import com.kafkaproducer.domain.model.Order;

public interface OrderPublisher {
    void publish(Order order);
}
