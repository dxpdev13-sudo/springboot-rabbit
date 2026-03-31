package com.example.rabbitdemo;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;

import com.example.rabbitdemo.config.RabbitConfig;

class RabbitConfigTest {

    private final RabbitConfig config = new RabbitConfig();

    @Test
    void directBeansShouldBeCreated() {
        DirectExchange directExchange = config.directExchange();
        Queue queue = config.demoQueue();
        Binding binding = config.directBinding(queue, directExchange);

        assertThat(directExchange.getName()).isEqualTo(RabbitConfig.EXCHANGE_NAME);
        assertThat(queue.getName()).isEqualTo(RabbitConfig.QUEUE_NAME);
        assertThat(binding.getRoutingKey()).isEqualTo(RabbitConfig.ROUTING_KEY);
        assertThat(binding.getExchange()).isEqualTo(RabbitConfig.EXCHANGE_NAME);
        assertThat(binding.getDestination()).isEqualTo(RabbitConfig.QUEUE_NAME);
    }

    @Test
    void topicBeansShouldBeCreated() {
        TopicExchange topicExchange = config.topicExchange();
        Queue topicQueue = config.topicQueue();
        Binding topicBinding = config.topicBinding(topicQueue, topicExchange);

        assertThat(topicExchange.getName()).isEqualTo(RabbitConfig.TOPIC_EXCHANGE_NAME);
        assertThat(topicQueue.getName()).isEqualTo(RabbitConfig.TOPIC_QUEUE_NAME);
        assertThat(topicBinding.getRoutingKey()).isEqualTo(RabbitConfig.TOPIC_ROUTING_KEY);
        assertThat(topicBinding.getExchange()).isEqualTo(RabbitConfig.TOPIC_EXCHANGE_NAME);
        assertThat(topicBinding.getDestination()).isEqualTo(RabbitConfig.TOPIC_QUEUE_NAME);
    }
}
