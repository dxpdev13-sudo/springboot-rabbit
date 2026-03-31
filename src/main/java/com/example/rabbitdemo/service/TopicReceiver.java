package com.example.rabbitdemo.service;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

import com.example.rabbitdemo.config.RabbitConfig;

@Service
public class TopicReceiver {

    @RabbitListener(queues = RabbitConfig.TOPIC_QUEUE_NAME)
    public void receive(String message) {
        System.out.println("[TopicReceiver] Received topic message: " + message);
    }
}
