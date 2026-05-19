# Exemplos de requisições

## Criar pedido

```bash
curl -X POST http://localhost:8081/orders \
  -H "Content-Type: application/json" \
  -d '{
    "id": "ord-001",
    "product": "Mouse",
    "quantity": 2,
    "amount": 129.90
  }'
```

Resposta esperada: `202 Accepted` (sem body).

## Criar múltiplos pedidos

```bash
# Pedido 1
curl -X POST http://localhost:8081/orders \
  -H "Content-Type: application/json" \
  -d '{"id":"ord-001","product":"Mouse","quantity":2,"amount":129.90}'

# Pedido 2
curl -X POST http://localhost:8081/orders \
  -H "Content-Type: application/json" \
  -d '{"id":"ord-002","product":"Teclado","quantity":1,"amount":249.90}'

# Pedido 3
curl -X POST http://localhost:8081/orders \
  -H "Content-Type: application/json" \
  -d '{"id":"ord-003","product":"Monitor","quantity":1,"amount":1899.00}'
```

## Requisição inválida (validação)

```bash
# Campo "id" ausente — retorna 400
curl -X POST http://localhost:8081/orders \
  -H "Content-Type: application/json" \
  -d '{"product":"Mouse","quantity":2,"amount":129.90}'
```

## Consultar pedidos persistidos

```bash
# Listar todos
aws --endpoint-url=http://localhost:4566 dynamodb scan --table-name orders --region us-east-1

# Buscar por ID
aws --endpoint-url=http://localhost:4566 dynamodb get-item \
  --table-name orders \
  --key '{"id":{"S":"ord-001"}}' \
  --region us-east-1
```

## Inspecionar mensagens no Kafka

```bash
# Listar tópicos
docker exec kafka kafka-topics --bootstrap-server localhost:9092 --list

# Consumir mensagens do tópico (modo debug)
docker exec kafka kafka-console-consumer \
  --bootstrap-server localhost:9092 \
  --topic orders \
  --from-beginning
```

Ou acesse o Kafka UI em `http://localhost:8085`.
