package com.example.rabbitdemo.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    public static final String EXCHANGE_NAME = "demo.direct.exchange";
    public static final String QUEUE_NAME = "demo.direct.queue";
    public static final String ROUTING_KEY = "demo.direct.key";

    public static final String TOPIC_EXCHANGE_NAME = "demo.topic.exchange";
    public static final String TOPIC_QUEUE_NAME = "demo.topic.queue";
    public static final String TOPIC_ROUTING_KEY = "demo.topic.*";

    @Bean
    public DirectExchange directExchange() {
        return new DirectExchange(EXCHANGE_NAME);
    }

    @Bean
    public Queue demoQueue() {
        return new Queue(QUEUE_NAME, true);
    }

    @Bean
    public Binding directBinding(Queue demoQueue, DirectExchange directExchange) {
        return BindingBuilder.bind(demoQueue).to(directExchange).with(ROUTING_KEY);
    }

    @Bean
    public TopicExchange topicExchange() {
        return new TopicExchange(TOPIC_EXCHANGE_NAME);
    }

    @Bean
    public Queue topicQueue() {
        return new Queue(TOPIC_QUEUE_NAME, true);
    }

    @Bean
    public Binding topicBinding(Queue topicQueue, TopicExchange topicExchange) {
        return BindingBuilder.bind(topicQueue).to(topicExchange).with(TOPIC_ROUTING_KEY);
    }
}
