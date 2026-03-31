package com.example.rabbitdemo.controller;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.junit.jupiter.api.extension.ExtendWith;

import com.example.rabbitdemo.service.Sender;
import com.example.rabbitdemo.service.TopicSender;

@ExtendWith(MockitoExtension.class)
class RabbitControllerTest {

    @Mock
    private Sender sender;

    @Mock
    private TopicSender topicSender;

    @InjectMocks
    private RabbitController controller;

    @Test
    void sendShouldDelegateToSender() {
        String result = controller.send("hello");

        verify(sender).send("hello");
        assertThat(result).isEqualTo("sent: hello");
    }

    @Test
    void sendTopicShouldDelegateToTopicSenderWithSplitRoutingKey() {
        String result = controller.sendTopic("demo.topic.key:hello-topic");

        verify(topicSender).send("hello-topic", "demo.topic.key");
        assertThat(result).isEqualTo("sent-topic: hello-topic key=demo.topic.key");
    }

    @Test
    void sendTopicShouldUseDefaultRoutingKeyWhenNoColon() {
        String result = controller.sendTopic("hello-wildcard-topic");

        verify(topicSender).send("hello-wildcard-topic", "demo.topic.key");
        assertThat(result).isEqualTo("sent-topic: hello-wildcard-topic key=demo.topic.key");
    }
}
