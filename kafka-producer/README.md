# Kafka Producer

Serviço que recebe pedidos via REST e publica no Apache Kafka.

## Stack

- Spring Boot 4.0, Java 21, Maven
- Spring WebMVC, Spring Kafka, Bean Validation

## Porta

`8081`

## Endpoints

| Método | Path | Descrição |
|---|---|---|
| `POST` | `/orders` | Recebe um pedido e publica no tópico Kafka `orders` |

### Request body

```json
{
  "id": "ord-001",
  "product": "Mouse",
  "quantity": 2,
  "amount": 129.90
}
```

### Respostas

| Código | Significado |
|---|---|
| `202 Accepted` | Pedido publicado com sucesso |
| `400 Bad Request` | Validação falhou (campo obrigatório ausente) |

## Arquitetura hexagonal

```
[POST /orders] ──> OrderController (infrastructure/rest)
                       │
                  OrderService (application)
                       │
              OrderPublisher (domain/port) ──> KafkaOrderPublisher (infrastructure/messaging) ──> Kafka
```

- **domain** — `Order` (record), `OrderPublisher` (interface)
- **application** — `OrderService` (caso de uso)
- **infrastructure** — `OrderController` (input adapter REST), `KafkaOrderPublisher` (output adapter Kafka)

## Configuração

```yaml
# application.yml
spring.kafka.producer.key-serializer: StringSerializer
spring.kafka.producer.value-serializer: JsonSerializer
app.kafka.topic: orders
```
