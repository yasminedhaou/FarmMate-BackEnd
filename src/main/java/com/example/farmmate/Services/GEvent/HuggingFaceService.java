package com.example.farmmate.Services.GEvent;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class HuggingFaceService {

    private static final String HUGGINGFACE_API_URL =
            "https://api-inference.huggingface.co/models/nlptown/bert-base-multilingual-uncased-sentiment";

    @Value("${apiKey}")
    private String apiKey;

    public String analyzeSentiment(String text) {
        RestTemplate restTemplate = new RestTemplate();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(apiKey); // 💡 Ici on utilise la clé via @Value

        String body = "{\"inputs\": \"" + text + "\"}";
        HttpEntity<String> entity = new HttpEntity<>(body, headers);

        ResponseEntity<String> response = restTemplate.postForEntity(
                HUGGINGFACE_API_URL,
                entity,
                String.class
        );

        return response.getBody();
    }
}
