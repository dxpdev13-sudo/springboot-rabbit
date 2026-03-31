package com.example.rabbitdemo.service;

import static org.mockito.Mockito.verify;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.junit.jupiter.api.extension.ExtendWith;

import com.example.rabbitdemo.config.RabbitConfig;

@ExtendWith(MockitoExtension.class)
class SenderTest {

    @Mock
    private RabbitTemplate rabbitTemplate;

    @Mock
    private DirectExchange directExchange;

    @InjectMocks
    private Sender sender;

    @Test
    void sendShouldUseDirectExchangeAndRoutingKey() {
        org.mockito.Mockito.when(directExchange.getName()).thenReturn(RabbitConfig.EXCHANGE_NAME);

        sender.send("test-message");

        verify(rabbitTemplate).convertAndSend(RabbitConfig.EXCHANGE_NAME, RabbitConfig.ROUTING_KEY, "test-message");
    }
}
