package com.security.hashing.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.Map;

@Service
public class TurnstileService {

    private final String SECRET_KEY = "0x4AAAAAADI5zFhE7h7Cq0Pq4AHAnc6pQzY";

    private static final String VERIFY_URL =
            "https://challenges.cloudflare.com/turnstile/v0/siteverify";

    public boolean isTokenValid(String token) {
        RestTemplate restTemplate = new RestTemplate();

        Map<String, String> body = Map.of(
                "secret", SECRET_KEY,
                "response", token
        );

        try {
            Map<String, Object> response = restTemplate.postForObject(VERIFY_URL, body, Map.class);
            return response != null && (Boolean) response.get("success");
        } catch (Exception e) {
            return false;
        }
    }
}
