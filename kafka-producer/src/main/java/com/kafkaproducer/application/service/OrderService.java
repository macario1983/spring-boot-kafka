package com.kafkaproducer.application.service;

import com.kafkaproducer.domain.model.Order;
import com.kafkaproducer.domain.port.OrderPublisher;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final OrderPublisher publisher;

    public OrderService(OrderPublisher publisher) {
        this.publisher = publisher;
    }

    public void process(Order order) {
        publisher.publish(order);
    }
}
