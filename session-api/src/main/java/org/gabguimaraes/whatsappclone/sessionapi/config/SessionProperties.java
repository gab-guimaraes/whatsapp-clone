package org.gabguimaraes.whatsappclone.sessionapi.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.time.Duration;

@ConfigurationProperties(prefix = "session")
public record SessionProperties(Duration ttl) {
}
