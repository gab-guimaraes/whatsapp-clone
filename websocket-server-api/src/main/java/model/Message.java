package model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;
import java.util.UUID;

public record Message(
        @NotNull
        @JsonProperty("sender_user_id")
        UUID senderUserId,

        @NotBlank
        String content,

        @NotNull
        @JsonProperty("conversation_id")
        UUID conversationId,

        @JsonProperty(value = "sent_at", access = JsonProperty.Access.READ_ONLY)
        LocalDateTime sentAt
) {

    public Message withSentAt(LocalDateTime timestamp) {
        return new Message(senderUserId, content, conversationId, timestamp);
    }
}
