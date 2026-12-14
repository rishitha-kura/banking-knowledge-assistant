package com.rishitha.banking_knowledge_assistant.service;

import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
public class OllamaService {

    private final RestTemplate restTemplate = new RestTemplate();

    public String askModel(String prompt) {

        String url = "http://localhost:11434/api/generate";

        Map<String, Object> body = Map.of(
                "model", "llama3.2",
                "prompt", prompt,
                "stream", false
        );

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Map<String, Object>> entity =
                new HttpEntity<>(body, headers);
@SuppressWarnings("unchecked")
Map<String, Object> response =
    (Map<String, Object>) restTemplate.postForObject(url, entity, Map.class);
        if (response != null && response.get("response") != null) {
            return response.get("response").toString();
        }

        return "No response from AI.";
    }
}