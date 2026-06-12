package controller;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
public class MessageController {

    public record MensagemSimples(String remetente, String texto) {}

    // Quando o Front-End enviar para "/app/enviar-mensagem", cai aqui!
    @MessageMapping("/enviar-mensagem")
    // O @SendTo pega o retorno deste método e joga automaticamente no rádio "/topic/sala-publica"
    @SendTo("/topic/sala-publica")
    public MensagemSimples receberEespalhar(MensagemSimples mensagem) {

        System.out.println("Chegou uma mensagem de: " + mensagem.remetente());

        // O que eu retornar aqui, o Spring vai cuspir de volta para TODOS os WebSockets conectados
        return mensagem;
    }
}