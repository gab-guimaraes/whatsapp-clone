package org.gabguimaraes.whatsappclone.sessionapi.controller;

import jakarta.validation.Valid;
import org.gabguimaraes.whatsappclone.sessionapi.model.Session;
import org.gabguimaraes.whatsappclone.sessionapi.service.SessionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/sessions")
public class SessionController {

    private final SessionService sessionService;

    public SessionController(SessionService sessionService) {
        this.sessionService = sessionService;
    }

    @PutMapping
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void upsert(@Valid @RequestBody Session session) {
        sessionService.upsert(session);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<Session> getByUserId(@PathVariable("userId") UUID userId) {
        return sessionService.findByUserId(userId)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
