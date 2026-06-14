package service;

import model.Message;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class MessageProducer {

    private static final Logger log = LoggerFactory.getLogger(MessageProducer.class);

    private final KafkaTemplate<String, Message> kafkaTemplate;
    private final String topic;

    public MessageProducer(
            KafkaTemplate<String, Message> kafkaTemplate,
            @Value("${app.kafka.send-message-topic}") String topic
    ) {
        this.kafkaTemplate = kafkaTemplate;
        this.topic = topic;
    }

    public void send(Message incomingMessage) {
        Message message = incomingMessage.withSentAt(LocalDateTime.now());
        String key = message.conversationId().toString();

        kafkaTemplate.send(topic, key, message)
                .whenComplete((result, error) -> {
                    if (error != null) {
                        log.error("Failed to publish message for conversationId={}", key, error);
                        return;
                    }

                    log.debug(
                            "Message published to topic={} partition={} offset={}",
                            topic,
                            result.getRecordMetadata().partition(),
                            result.getRecordMetadata().offset()
                    );
                });
    }
}
