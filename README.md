# kafka-producer-service

Spring Boot microservice that publishes messages to a Confluent Kafka topic.

## Prerequisites

- Java 17+
- Maven 3.8+
- Confluent Cloud account (or local Kafka via Docker)

## Configuration

Set the following environment variables before running:

| Variable                      | Description                         |
|-------------------------------|-------------------------------------|
| `CONFLUENT_BOOTSTRAP_SERVERS` | Confluent Cloud bootstrap server    |
| `CONFLUENT_API_KEY`           | Confluent Cloud API key             |
| `CONFLUENT_API_SECRET`        | Confluent Cloud API secret          |

## Build & Run

```bash
mvn clean package
java -jar target/kafka-producer-service-0.0.1-SNAPSHOT.jar
```

Or with Maven:

```bash
mvn spring-boot:run
```

## API

### Send a message

```
POST /api/messages
Content-Type: application/json

{
  "key": "optional-key",
  "message": "Hello from the producer!"
}
```

Response:

```json
{
  "status": "accepted",
  "detail": "Message submitted to Kafka"
}
```

## Health Check

```
GET /actuator/health
```

