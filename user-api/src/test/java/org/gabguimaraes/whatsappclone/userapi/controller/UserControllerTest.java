package org.gabguimaraes.whatsappclone.userapi.controller;

import org.gabguimaraes.whatsappclone.userapi.model.User;
import org.gabguimaraes.whatsappclone.userapi.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.setup.MockMvcBuilders.standaloneSetup;

class UserControllerTest {

    @Test
    void createsUser() throws Exception {
        UserService service = mock(UserService.class);
        String generatedUserId = "6506c2a6-d935-4ca4-a0be-7f74f8ab6daa";
        LocalDateTime createdAt = LocalDateTime.of(2026, 6, 12, 10, 30);
        User createdUser = new User(
                generatedUserId,
                "Gabriel Guimaraes",
                "https://example.com/profile.jpg",
                createdAt
        );
        when(service.create(any(User.class))).thenReturn(createdUser);
        MockMvc mockMvc = standaloneSetup(new UserController(service)).build();

        mockMvc.perform(post("/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "name": "Gabriel Guimaraes",
                                  "profile_picture_url": "https://example.com/profile.jpg"
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.user_id").value(generatedUserId))
                .andExpect(jsonPath("$.name").value("Gabriel Guimaraes"))
                .andExpect(jsonPath("$.profile_picture_url").value("https://example.com/profile.jpg"))
                .andExpect(jsonPath("$.created_at").value("2026-06-12T10:30:00"));
    }

    @Test
    void rejectsUserWithoutName() throws Exception {
        UserService service = mock(UserService.class);
        MockMvc mockMvc = standaloneSetup(new UserController(service)).build();

        mockMvc.perform(post("/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "profile_picture_url": "https://example.com/profile.jpg"
                                }
                                """))
                .andExpect(status().isBadRequest());
    }
}
