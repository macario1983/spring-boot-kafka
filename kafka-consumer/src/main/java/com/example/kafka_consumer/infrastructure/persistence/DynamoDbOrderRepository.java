package com.example.kafka_consumer.infrastructure.persistence;

import com.example.kafka_consumer.domain.model.Order;
import com.example.kafka_consumer.domain.port.OrderRepository;
import org.springframework.stereotype.Component;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbTable;

@Component
public class DynamoDbOrderRepository implements OrderRepository {

    private final DynamoDbTable<OrderEntity> orderTable;

    public DynamoDbOrderRepository(DynamoDbTable<OrderEntity> orderTable) {
        this.orderTable = orderTable;
    }

    @Override
    public void save(Order order) {
        orderTable.putItem(OrderEntity.from(order));
    }
}
