package com.example.rabbitdemo.service;

import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import com.example.rabbitdemo.config.RabbitConfig;

@Service
public class TopicSender {

    private final RabbitTemplate rabbitTemplate;
    private final TopicExchange topicExchange;

    public TopicSender(RabbitTemplate rabbitTemplate, TopicExchange topicExchange) {
        this.rabbitTemplate = rabbitTemplate;
        this.topicExchange = topicExchange;
    }

    public void send(String message, String routingKey) {
        System.out.println("[TopicSender] Sending message: " + message + " with routing key=" + routingKey);
        rabbitTemplate.convertAndSend(topicExchange.getName(), routingKey, message);
    }

    public void sendDemo(String message) {
        send(message, "demo.topic.key");
    }
}
