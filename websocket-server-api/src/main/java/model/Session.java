package model;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.UUID;

public record Session(
        @JsonProperty("user_id")
        UUID userId,

        @JsonProperty("websocket_server")
        String websocketServer
) {
}
