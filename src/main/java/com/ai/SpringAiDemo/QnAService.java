package com.ai.SpringAiDemo;

import com.ai.SpringAiDemo.dto.OllamaRequest;
import com.ai.SpringAiDemo.dto.OllamaResponse;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class QnAService {

    private final RestTemplate restTemplate = new RestTemplate();

    public String askQuestion(String question) {

        String url = "http://localhost:11434/api/generate";

        OllamaRequest requestBody =
                new OllamaRequest("llama3", question, false);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<OllamaRequest> request =
                new HttpEntity<>(requestBody, headers);

        ResponseEntity<OllamaResponse> response =
                restTemplate.postForEntity(
                        url,
                        request,
                        OllamaResponse.class
                );

        return response.getBody().getResponse();
    }
}