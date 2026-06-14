package service;

import model.Message;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class MessageProducerTest {

    @Test
    void publishesMessageUsingConversationIdAsKey() {
        @SuppressWarnings("unchecked")
        KafkaTemplate<String, Message> kafkaTemplate = mock(KafkaTemplate.class);
        MessageProducer producer = new MessageProducer(kafkaTemplate, "send-message-topic");
        UUID senderUserId = UUID.fromString("6506c2a6-d935-4ca4-a0be-7f74f8ab6daa");
        UUID conversationId = UUID.fromString("b9cb0815-f283-4fe8-8d9a-9f2f4dc88331");
        Message incomingMessage = new Message(senderUserId, "Hello", conversationId, null);
        CompletableFuture<SendResult<String, Message>> future = new CompletableFuture<>();
        when(kafkaTemplate.send(
                eq("send-message-topic"),
                eq(conversationId.toString()),
                any(Message.class)
        )).thenReturn(future);

        producer.send(incomingMessage);

        ArgumentCaptor<Message> messageCaptor = ArgumentCaptor.forClass(Message.class);
        verify(kafkaTemplate).send(
                eq("send-message-topic"),
                eq(conversationId.toString()),
                messageCaptor.capture()
        );
        Message publishedMessage = messageCaptor.getValue();
        assertEquals(senderUserId, publishedMessage.senderUserId());
        assertEquals(conversationId, publishedMessage.conversationId());
        assertEquals("Hello", publishedMessage.content());
        assertNotNull(publishedMessage.sentAt());
    }
}
