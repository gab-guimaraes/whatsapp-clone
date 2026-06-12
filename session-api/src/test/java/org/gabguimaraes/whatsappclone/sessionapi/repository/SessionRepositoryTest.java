package org.gabguimaraes.whatsappclone.sessionapi.repository;

import org.gabguimaraes.whatsappclone.sessionapi.config.SessionProperties;
import org.gabguimaraes.whatsappclone.sessionapi.model.Session;
import org.junit.jupiter.api.Test;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.ValueOperations;

import java.time.Duration;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class SessionRepositoryTest {

    @Test
    void upsertsSessionWithConfiguredTtl() {
        StringRedisTemplate redisTemplate = mock(StringRedisTemplate.class);
        @SuppressWarnings("unchecked")
        ValueOperations<String, String> valueOperations = mock(ValueOperations.class);
        Duration ttl = Duration.ofMinutes(5);
        SessionRepository repository = new SessionRepository(
                redisTemplate,
                new SessionProperties(ttl)
        );
        UUID userId = UUID.fromString("6506c2a6-d935-4ca4-a0be-7f74f8ab6daa");
        Session session = new Session(userId, "websocket-server-1");
        when(redisTemplate.opsForValue()).thenReturn(valueOperations);

        repository.upsert(session);

        verify(valueOperations).set(userId.toString(), "websocket-server-1", ttl);
    }

    @Test
    void findsSessionByUserId() {
        StringRedisTemplate redisTemplate = mock(StringRedisTemplate.class);
        @SuppressWarnings("unchecked")
        ValueOperations<String, String> valueOperations = mock(ValueOperations.class);
        SessionRepository repository = new SessionRepository(
                redisTemplate,
                new SessionProperties(Duration.ofMinutes(5))
        );
        UUID userId = UUID.fromString("6506c2a6-d935-4ca4-a0be-7f74f8ab6daa");
        when(redisTemplate.opsForValue()).thenReturn(valueOperations);
        when(valueOperations.get(userId.toString())).thenReturn("websocket-server-1");

        Session session = repository.findByUserId(userId).orElseThrow();

        assertEquals(userId, session.userId());
        assertEquals("websocket-server-1", session.websocketServer());
    }

    @Test
    void returnsEmptyWhenSessionDoesNotExist() {
        StringRedisTemplate redisTemplate = mock(StringRedisTemplate.class);
        @SuppressWarnings("unchecked")
        ValueOperations<String, String> valueOperations = mock(ValueOperations.class);
        SessionRepository repository = new SessionRepository(
                redisTemplate,
                new SessionProperties(Duration.ofMinutes(5))
        );
        UUID userId = UUID.fromString("6506c2a6-d935-4ca4-a0be-7f74f8ab6daa");
        when(redisTemplate.opsForValue()).thenReturn(valueOperations);
        when(valueOperations.get(userId.toString())).thenReturn(null);

        assertTrue(repository.findByUserId(userId).isEmpty());
    }
}
