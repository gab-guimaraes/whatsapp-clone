package org.gabguimaraes.whatsappclone.userapi.service;

import org.gabguimaraes.whatsappclone.userapi.model.User;
import org.gabguimaraes.whatsappclone.userapi.repository.UserRepository;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class UserServiceTest {

    @Test
    void createsUserWithApiGeneratedIdAndTimestamp() {
        UserRepository repository = mock(UserRepository.class);
        UserService service = new UserService(repository);
        User user = new User(
                null,
                "Gabriel Guimaraes",
                "https://example.com/profile.jpg",
                LocalDateTime.of(2000, 1, 1, 0, 0)
        );
        when(repository.save(user)).thenReturn(user);
        LocalDateTime beforeCreation = LocalDateTime.now();

        User createdUser = service.create(user);

        LocalDateTime afterCreation = LocalDateTime.now();
        assertNotNull(createdUser.getUserId());
        UUID.fromString(createdUser.getUserId());
        assertFalse(createdUser.getCreatedAt().isBefore(beforeCreation));
        assertFalse(createdUser.getCreatedAt().isAfter(afterCreation));
        verify(repository).save(user);
    }
}
