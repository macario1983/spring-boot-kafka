package com.example.kafka_consumer.application.service;

import com.example.kafka_consumer.domain.model.Order;
import com.example.kafka_consumer.domain.port.OrderRepository;
import org.springframework.stereotype.Service;

@Service
public class OrderConsumerService {

    private final OrderRepository orderRepository;

    public OrderConsumerService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public void process(Order order) {
        orderRepository.save(order);
    }
}
