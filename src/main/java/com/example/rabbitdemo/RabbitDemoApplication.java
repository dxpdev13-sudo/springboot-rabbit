package com.example.rabbitdemo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.rabbitdemo.service.Sender;
import com.example.rabbitdemo.service.TopicSender;

@SpringBootApplication
public class RabbitDemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(RabbitDemoApplication.class, args);
    }

    @Bean
    CommandLineRunner runner(Sender sender, TopicSender topicSender) {
        return args -> {
            String message = "Hello RabbitMQ from POC direct exchange";
            sender.send(message);

            String topicMessage = "Hello RabbitMQ from POC topic exchange";
            topicSender.send(topicMessage, "demo.topic.key");
        };
    }
}
