package config;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        // 1. A CONEXÃO: É aqui que o Front-End vai bater para fazer o Handshake
        registry.addEndpoint("/ws-connect").setAllowedOriginPatterns("*").withSockJS();
    }

    @Override
    public void configureMessageBroker(MessageBrokerRegistry registry) {
        // 2. O RÁDIO (Onde os clientes escutam):
        // Tudo que o servidor quiser espalhar, vai começar com "/topic"
        registry.enableSimpleBroker("/topic");

        // 3. O MICROFONE (Onde os clientes falam):
        // Tudo que o front-end enviar para o servidor, deve começar com "/app"
        registry.setApplicationDestinationPrefixes("/app");
    }
}