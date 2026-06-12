package controller;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
public class MessageController {

    public record MensagemSimples(String remetente, String texto) {}

    @MessageMapping("/enviar-mensagem")

    @SendTo("/topic/sala-publica")
    public MensagemSimples receberEespalhar(MensagemSimples mensagem) {
        System.out.println("Chegou uma mensagem de: " + mensagem.remetente());
        return mensagem;
    }
}
