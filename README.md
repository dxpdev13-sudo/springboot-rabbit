# RabbitMQ Spring Boot Direct Exchange POC

This is a small proof of concept for RabbitMQ integration using Spring Boot with a direct exchange, queue, and routing key.

## Components
- Exchange: `demo.direct.exchange`
- Queue: `demo.direct.queue`
- Routing key: `demo.direct.key`

## Setup
1. Start RabbitMQ server locally:
   - `docker run -d --name rabbitmq -p 5672:5672 -p 15672:15672 rabbitmq:3-management`
2. Build the application:
   - `mvn -f rabbit-demo/pom.xml clean package`
3. Run the application:
   - `mvn -f rabbit-demo spring-boot:run`

## Test
1. On startup, a test message is sent through `CommandLineRunner`.
2. Use curl to send custom messages:
   - `curl -X POST -H "Content-Type: text/plain" -d "Hello from REST" http://localhost:8080/api/rabbit/send`
3. Watch the console logs for `[Sender]`, `[Receiver]`, and `[TopicReceiver]` output.

## Topic Exchange Demo
- Topic exchange: `demo.topic.exchange`
- Queue: `demo.topic.queue`
- Binding routing pattern: `demo.topic.*`

### Topic test
- `curl -X POST -H "Content-Type: text/plain" -d "demo.topic.key:Hello topic" http://localhost:8080/api/rabbit/send-topic`
- Optionally send other patterns: `demo.topic.other:Another Message`

## Notes
- This POC uses direct exchange binding with static routing key and topic exchange with wildcard routing.
- Adjust `src/main/resources/application.yml` if RabbitMQ is not on localhost.
