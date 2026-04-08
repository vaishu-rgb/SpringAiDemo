package com.ai.SpringAiDemo;

import com.ai.SpringAiDemo.dto.OllamaRequest;
import com.ai.SpringAiDemo.dto.OllamaResponse;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class RecipeService {

    private final RestTemplate restTemplate = new RestTemplate();

    public String generateRecipe(String ingredients) {

        String prompt = """
                You are a professional chef.

                Create a detailed recipe using these ingredients: %s

                Format strictly as:

                Title:
                Preparation Time:
                Cooking Time:
                Ingredients:
                Steps:
                """.formatted(ingredients);

        String url = "http://localhost:11434/api/generate";

        OllamaRequest requestBody =
                new OllamaRequest("llama3", prompt, false);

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