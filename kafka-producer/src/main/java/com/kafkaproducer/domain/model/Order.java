package com.kafkaproducer.domain.model;

import java.math.BigDecimal;

public record Order(String id, String product, int quantity, BigDecimal amount) {}
