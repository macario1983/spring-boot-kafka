# Kafka Consumer

Serviço que consome pedidos do Apache Kafka e persiste no DynamoDB (Floci).

## Stack

- Spring Boot 4.0, Java 21, Maven
- Spring WebMVC, Spring Kafka, AWS SDK DynamoDB Enhanced

## Porta

`8082`

## Comportamento

Ouve o tópico Kafka `orders` (`orders-consumer-group`) e para cada mensagem recebida faz `putItem` na tabela DynamoDB `orders`.

A mensagem é recebida como `String` e desserializada manualmente via Jackson 3 `ObjectMapper` (compatível com Spring Boot 4.0).

## Arquitetura hexagonal

```
Kafka ──> KafkaOrderListener (infrastructure/messaging)
                       │
              OrderConsumerService (application)
                       │
              OrderRepository (domain/port) ──> DynamoDbOrderRepository (infrastructure/persistence) ──> DynamoDB (Floci)
```

- **domain** — `Order` (record), `OrderRepository` (interface)
- **application** — `OrderConsumerService` (caso de uso)
- **infrastructure** — `KafkaOrderListener` (input adapter Kafka), `DynamoDbOrderRepository` (output adapter DynamoDB)

## Configuração

```yaml
# application.yml
spring.kafka.consumer.group-id: orders-consumer-group
spring.kafka.consumer.value-deserializer: StringDeserializer
aws.dynamodb.endpoint: http://localhost:4566
```

## Verificar dados

```bash
aws --endpoint-url=http://localhost:4566 dynamodb scan --table-name orders --region us-east-1
```
