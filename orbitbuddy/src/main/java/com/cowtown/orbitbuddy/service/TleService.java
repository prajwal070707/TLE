package com.cowtown.orbitbuddy.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class TleService {

    private final RestClient client;

    public TleService() {
        this.client = RestClient.builder()
                .baseUrl("https://celestrak.org")
                .build();
    }

    public String fetchTleData() {
        return client.get()
                .uri("/NORAD/elements/gp.php?GROUP=noaa&FORMAT=tle")
                .retrieve()
                .body(String.class); // Plain text response
    }
}
