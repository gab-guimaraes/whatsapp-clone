package org.gabguimaraes.whatsappclone.sessionapi.repository;

import org.gabguimaraes.whatsappclone.sessionapi.config.SessionProperties;
import org.gabguimaraes.whatsappclone.sessionapi.model.Session;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public class SessionRepository {

    private final StringRedisTemplate redisTemplate;
    private final SessionProperties properties;

    public SessionRepository(StringRedisTemplate redisTemplate, SessionProperties properties) {
        this.redisTemplate = redisTemplate;
        this.properties = properties;
    }

    public void upsert(Session session) {
        redisTemplate.opsForValue().set(
                session.userId().toString(),
                session.websocketServer(),
                properties.ttl()
        );
    }

    public Optional<Session> findByUserId(UUID userId) {
        String websocketServer = redisTemplate.opsForValue().get(userId.toString());
        return Optional.ofNullable(websocketServer)
                .map(server -> new Session(userId, server));
    }
}
