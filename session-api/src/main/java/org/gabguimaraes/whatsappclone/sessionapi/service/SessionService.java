package org.gabguimaraes.whatsappclone.sessionapi.service;

import org.gabguimaraes.whatsappclone.sessionapi.model.Session;
import org.gabguimaraes.whatsappclone.sessionapi.repository.SessionRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class SessionService {

    private final SessionRepository sessionRepository;

    public SessionService(SessionRepository sessionRepository) {
        this.sessionRepository = sessionRepository;
    }

    public void upsert(Session session) {
        sessionRepository.upsert(session);
    }

    public Optional<Session> findByUserId(UUID userId) {
        return sessionRepository.findByUserId(userId);
    }
}
