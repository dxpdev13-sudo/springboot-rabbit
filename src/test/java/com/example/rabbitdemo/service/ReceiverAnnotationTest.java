package com.example.rabbitdemo.service;

import static org.assertj.core.api.Assertions.assertThat;

import java.lang.reflect.Method;

import org.junit.jupiter.api.Test;
import org.springframework.amqp.rabbit.annotation.RabbitListener;

class ReceiverAnnotationTest {

    @Test
    void receiverShouldHaveRabbitListener() throws NoSuchMethodException {
        Method receiveMethod = Receiver.class.getMethod("receive", String.class);
        assertThat(receiveMethod.isAnnotationPresent(RabbitListener.class)).isTrue();

        RabbitListener listener = receiveMethod.getAnnotation(RabbitListener.class);
        assertThat(listener.queues()).containsExactly("demo.direct.queue");
    }

    @Test
    void topicReceiverShouldHaveRabbitListener() throws NoSuchMethodException {
        Method receiveMethod = TopicReceiver.class.getMethod("receive", String.class);
        assertThat(receiveMethod.isAnnotationPresent(RabbitListener.class)).isTrue();

        RabbitListener listener = receiveMethod.getAnnotation(RabbitListener.class);
        assertThat(listener.queues()).containsExactly("demo.topic.queue");
    }
}
