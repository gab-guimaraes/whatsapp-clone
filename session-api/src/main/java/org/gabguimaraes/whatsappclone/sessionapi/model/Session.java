package org.gabguimaraes.whatsappclone.sessionapi.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record Session(
        @NotNull
        @JsonProperty("user_id")
        UUID userId,

        @NotBlank
        @JsonProperty("websocket_server")
        String websocketServer
) {
}
