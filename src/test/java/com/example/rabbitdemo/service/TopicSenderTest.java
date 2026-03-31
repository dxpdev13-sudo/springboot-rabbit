package com.example.rabbitdemo.service;

import static org.mockito.Mockito.verify;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.junit.jupiter.api.extension.ExtendWith;

@ExtendWith(MockitoExtension.class)
class TopicSenderTest {

    @Mock
    private RabbitTemplate rabbitTemplate;

    @Mock
    private TopicExchange topicExchange;

    @InjectMocks
    private TopicSender topicSender;

    @Test
    void sendShouldUseTopicExchangeAndProvidedRoutingKey() {
        org.mockito.Mockito.when(topicExchange.getName()).thenReturn("demo.topic.exchange");

        topicSender.send("topic-message", "demo.topic.key");

        verify(rabbitTemplate).convertAndSend("demo.topic.exchange", "demo.topic.key", "topic-message");
    }
}
