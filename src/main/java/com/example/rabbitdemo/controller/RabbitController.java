package com.example.rabbitdemo.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.rabbitdemo.service.Sender;
import com.example.rabbitdemo.service.TopicSender;

@RestController
@RequestMapping("/api/rabbit")
public class RabbitController {

    private final Sender sender;
    private final TopicSender topicSender;

    public RabbitController(Sender sender, TopicSender topicSender) {
        this.sender = sender;
        this.topicSender = topicSender;
    }

    @PostMapping("/send")
    public String send(@RequestBody String message) {
        sender.send(message);
        return "sent: " + message;
    }

    @PostMapping("/send-topic")
    public String sendTopic(@RequestBody String payload) {
        // payload should be e.g. "demo.topic.key:Hello"
        String[] parts = payload.split(":", 2);
        String routingKey = parts.length > 1 ? parts[0] : "demo.topic.key";
        String message = parts.length > 1 ? parts[1] : payload;
        topicSender.send(message, routingKey);
        return "sent-topic: " + message + " key=" + routingKey;
    }
}
