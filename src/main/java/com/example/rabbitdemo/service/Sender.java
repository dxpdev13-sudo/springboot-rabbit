package com.example.rabbitdemo.service;

import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import com.example.rabbitdemo.config.RabbitConfig;

@Service
public class Sender {

    private final RabbitTemplate rabbitTemplate;
    private final DirectExchange directExchange;

    public Sender(RabbitTemplate rabbitTemplate, DirectExchange directExchange) {
        this.rabbitTemplate = rabbitTemplate;
        this.directExchange = directExchange;
    }

    public void send(String message) {
        System.out.println("[Sender] Sending message: " + message);
        rabbitTemplate.convertAndSend(directExchange.getName(), RabbitConfig.ROUTING_KEY, message);
    }
}
