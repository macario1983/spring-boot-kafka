# Spring Boot + Kafka + DynamoDB

Projeto de estudo com dois microserviços Spring Boot comunicando via Apache Kafka, com persistência em DynamoDB usando o [Floci](https://floci.io/) como emulador AWS local (gratuito, MIT).

## Arquitetura

```
[POST /orders] ──> Producer (:8081) ──> Kafka (:9092) ──> Consumer (:8082) ──> DynamoDB (Floci :4566)
```

Ambos os serviços implementam **arquitetura hexagonal** (ports & adapters):

- **domain** — modelo de domínio e interfaces (ports)
- **application** — casos de uso
- **infrastructure** — adaptadores de entrada/saída (REST, Kafka, DynamoDB)

## Pré-requisitos

- Java 21
- Docker + Docker Compose
- Maven (wrapper incluso)

## Subir a infraestrutura

```bash
docker compose up -d
```

Serviços:

| Serviço | Porta | Descrição |
|---|---|---|
| Kafka (KRaft) | 9092 | Broker Apache Kafka |
| Kafka UI | 8085 | Interface web para inspecionar tópicos |
| Floci | 4566 | Emulador AWS (DynamoDB) |

Criar a tabela no DynamoDB:

```bash
aws --endpoint-url=http://localhost:4566 dynamodb create-table \
  --table-name orders \
  --attribute-definitions AttributeName=id,AttributeType=S \
  --key-schema AttributeName=id,KeyType=HASH \
  --billing-mode PAY_PER_REQUEST \
  --region us-east-1
```

## Rodar as aplicações

```bash
# Terminal 1 — Producer
cd kafka-producer
./mvnw spring-boot:run

# Terminal 2 — Consumer
cd kafka-consumer
./mvnw spring-boot:run
```

## Testar o fluxo

```bash
curl -X POST http://localhost:8081/orders \
  -H "Content-Type: application/json" \
  -d '{"id":"ord-001","product":"Mouse","quantity":2,"amount":129.90}'
```

Verificar os dados no DynamoDB:

```bash
aws --endpoint-url=http://localhost:4566 dynamodb scan --table-name orders --region us-east-1
```

## Estrutura do projeto

```
spring-boot-kafka/
├── docker-compose.yml              # Kafka + Kafka UI + Floci
├── kafka-producer/                 # Spring Boot 4.0 — expõe REST, publica no Kafka
│   └── src/main/java/com/kafkaproducer/
│       ├── domain/
│       │   ├── model/Order.java
│       │   └── port/OrderPublisher.java
│       ├── application/
│       │   └── service/OrderService.java
│       └── infrastructure/
│           ├── rest/OrderController.java
│           └── messaging/KafkaOrderPublisher.java
└── kafka-consumer/                 # Spring Boot 4.0 — consome do Kafka, persiste no DynamoDB
    └── src/main/java/com/example/kafka_consumer/
        ├── domain/
        │   ├── model/Order.java
        │   └── port/OrderRepository.java
        ├── application/
        │   └── service/OrderConsumerService.java
        └── infrastructure/
            ├── messaging/KafkaOrderListener.java
            └── persistence/
                ├── DynamoDbConfig.java
                ├── OrderEntity.java
                └── DynamoDbOrderRepository.java
```

## Stack

| Camada | Tecnologia |
|---|---|
| Linguagem | Java 21 |
| Framework | Spring Boot 4.0 |
| Mensageria | Apache Kafka (KRaft) |
| Banco | DynamoDB (Floci emulator) |
| Infra | Docker Compose |
