package controller;

import model.Message;
import org.junit.jupiter.api.Test;
import service.MessageProducer;

import java.util.UUID;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

class MessageControllerTest {

    @Test
    void delegatesMessageToKafkaProducer() {
        MessageProducer producer = mock(MessageProducer.class);
        MessageController controller = new MessageController(producer);
        Message message = new Message(
                UUID.fromString("6506c2a6-d935-4ca4-a0be-7f74f8ab6daa"),
                "Hello",
                UUID.fromString("b9cb0815-f283-4fe8-8d9a-9f2f4dc88331"),
                null
        );

        controller.send(message);

        verify(producer).send(message);
    }
}
