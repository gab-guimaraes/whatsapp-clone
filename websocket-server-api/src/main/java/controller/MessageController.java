package controller;

import jakarta.validation.Valid;
import model.Message;
import service.MessageProducer;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.stereotype.Controller;

@Controller
public class MessageController {

    private final MessageProducer messageProducer;

    public MessageController(MessageProducer messageProducer) {
        this.messageProducer = messageProducer;
    }

    @MessageMapping("/enviar-mensagem")
    public void send(@Valid Message message) {
        messageProducer.send(message);
    }
}
