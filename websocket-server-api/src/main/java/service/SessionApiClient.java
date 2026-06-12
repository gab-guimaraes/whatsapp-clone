package service;

import model.Session;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class SessionApiClient {

    private final RestClient restClient;

    public SessionApiClient(@Value("${app.session-api.base-url}") String sessionApiBaseUrl) {
        this.restClient = RestClient.builder()
                .baseUrl(sessionApiBaseUrl)
                .build();
    }

    public void upsert(Session session) {
        restClient.put()
                .uri("/sessions")
                .contentType(MediaType.APPLICATION_JSON)
                .body(session)
                .retrieve()
                .toBodilessEntity();
    }
}
