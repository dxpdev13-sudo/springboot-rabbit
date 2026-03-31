package com.example.rabbitdemo.service;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

import com.example.rabbitdemo.config.RabbitConfig;

@Service
public class Receiver {

    @RabbitListener(queues = RabbitConfig.QUEUE_NAME)
    public void receive(String message) {
        System.out.println("[Receiver] Received message: " + message);
    }
}
