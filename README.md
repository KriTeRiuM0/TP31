# Event-Driven Microservices Architecture

**Author:** Soufiane Aboualam

This repository demonstrates the implementation of an Event-Driven Architecture (EDA) using **Spring Cloud Stream** and **RabbitMQ**.

## 🚀 Project Structure

The solution is divided into decoupled microservices:

1.  **Producer Service** (`microservices-messaging-producer`)
    -   Responsible for publishing business events.
    -   Uses functional bean definitions (`java.util.function.Supplier`).

2.  **Consumer Service** (`microservices-messaging-consumer`)
    -   Subscribes to event streams.
    -   Processes messages in real-time (`java.util.function.Consumer`).

3.  **Legacy Consumer** (`spring-rabbitmq-consumer`)
    -   Demonstrates standard AMQP listener implementation.

## 🛠️ Technology Stack
-   **Java 17**
-   **Spring Boot 3**
-   **Spring Cloud Stream**
-   **RabbitMQ** (Message Broker)
-   **Docker**

## 📦 Deployment

Ensure RabbitMQ is running locally or via Docker:
```bash
docker run -d --name rabbitmq -p 5672:5672 -p 15672:15672 rabbitmq:management
```

### Start Services
Run the producer and consumer applications independently.
Events triggered in the Producer will be instantaneously consumed by the subscriber services.

---
*Designed & Implemented by Soufiane Aboualam.*
