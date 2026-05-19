package com.example.kafka_consumer.domain.model;

import java.math.BigDecimal;

public record Order(String id, String product, int quantity, BigDecimal amount) {}
