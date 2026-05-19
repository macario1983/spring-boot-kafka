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

### Exemplos de requisição

```bash
# Criar pedido
curl -X POST http://localhost:8081/orders \
  -H "Content-Type: application/json" \
  -d '{"id":"ord-001","product":"Mouse","quantity":2,"amount":129.90}'

# Múltiplos pedidos
curl -X POST http://localhost:8081/orders \
  -H "Content-Type: application/json" \
  -d '{"id":"ord-002","product":"Teclado","quantity":1,"amount":249.90}'

curl -X POST http://localhost:8081/orders \
  -H "Content-Type: application/json" \
  -d '{"id":"ord-003","product":"Monitor","quantity":1,"amount":1899.00}'

# Pedido inválido (campo id ausente) — retorna 400
curl -X POST http://localhost:8081/orders \
  -H "Content-Type: application/json" \
  -d '{"product":"Mouse","quantity":2,"amount":129.90}'
```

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
spring.kafka.producer.value-serializer: StringSerializer
app.kafka.topic: orders
```
