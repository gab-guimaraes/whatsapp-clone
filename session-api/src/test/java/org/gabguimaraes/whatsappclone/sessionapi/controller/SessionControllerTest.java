package org.gabguimaraes.whatsappclone.sessionapi.controller;

import org.gabguimaraes.whatsappclone.sessionapi.model.Session;
import org.gabguimaraes.whatsappclone.sessionapi.service.SessionService;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Optional;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.setup.MockMvcBuilders.standaloneSetup;

class SessionControllerTest {

    @Test
    void upsertsSession() throws Exception {
        SessionService service = mock(SessionService.class);
        MockMvc mockMvc = standaloneSetup(new SessionController(service)).build();

        mockMvc.perform(put("/sessions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "user_id": "6506c2a6-d935-4ca4-a0be-7f74f8ab6daa",
                                  "websocket_server": "websocket-server-1"
                                }
                                """))
                .andExpect(status().isNoContent());

        verify(service).upsert(any(Session.class));
    }

    @Test
    void rejectsInvalidUserId() throws Exception {
        SessionService service = mock(SessionService.class);
        MockMvc mockMvc = standaloneSetup(new SessionController(service)).build();

        mockMvc.perform(put("/sessions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "user_id": "invalid-uuid",
                                  "websocket_server": "websocket-server-1"
                                }
                                """))
                .andExpect(status().isBadRequest());
    }

    @Test
    void getsSessionByUserId() throws Exception {
        SessionService service = mock(SessionService.class);
        UUID userId = UUID.fromString("6506c2a6-d935-4ca4-a0be-7f74f8ab6daa");
        when(service.findByUserId(userId))
                .thenReturn(Optional.of(new Session(userId, "websocket-server-1")));
        MockMvc mockMvc = standaloneSetup(new SessionController(service)).build();

        mockMvc.perform(get("/sessions/{userId}", userId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.user_id").value(userId.toString()))
                .andExpect(jsonPath("$.websocket_server").value("websocket-server-1"));
    }

    @Test
    void returnsNotFoundWhenSessionDoesNotExist() throws Exception {
        SessionService service = mock(SessionService.class);
        UUID userId = UUID.fromString("6506c2a6-d935-4ca4-a0be-7f74f8ab6daa");
        when(service.findByUserId(userId)).thenReturn(Optional.empty());
        MockMvc mockMvc = standaloneSetup(new SessionController(service)).build();

        mockMvc.perform(get("/sessions/{userId}", userId))
                .andExpect(status().isNotFound());
    }
}
