package service;

import model.Session;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.messaging.Message;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.socket.messaging.SessionConnectEvent;
import org.springframework.context.event.EventListener;

import java.util.UUID;

@Service
public class WebSocketConnectListener {

    private static final Logger log = LoggerFactory.getLogger(WebSocketConnectListener.class);

    private final SessionApiClient sessionApiClient;
    private final String websocketServerUrl;

    public WebSocketConnectListener(
            SessionApiClient sessionApiClient,
            @Value("${app.websocket-server.url}") String websocketServerUrl
    ) {
        this.sessionApiClient = sessionApiClient;
        this.websocketServerUrl = websocketServerUrl;
    }

    @EventListener
    public void handleWebSocketConnect(SessionConnectEvent event) {
        Message<?> message = event.getMessage();
        StompHeaderAccessor accessor = StompHeaderAccessor.wrap(message);
        String userIdHeader = accessor.getFirstNativeHeader("user-id");

        if (userIdHeader == null || userIdHeader.isBlank()) {
            log.warn("WebSocket conectado sem header user-id. Sessão não foi registrada na session-api.");
            return;
        }

        try {
            UUID userId = UUID.fromString(userIdHeader);
            sessionApiClient.upsert(new Session(userId, websocketServerUrl));
            log.info("Session registrada para userId={} em {}", userId, websocketServerUrl);
        } catch (IllegalArgumentException ex) {
            log.warn("Header user-id inválido recebido na conexão do websocket: {}", userIdHeader);
        } catch (RestClientException ex) {
            log.error("Falha ao registrar a session na session-api para userId={}", userIdHeader, ex);
        }
    }
}
