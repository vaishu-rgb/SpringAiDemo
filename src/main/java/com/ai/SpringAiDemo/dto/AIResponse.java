package com.ai.SpringAiDemo.dto;

public class AIResponse {

    private final String response;

    public AIResponse(String response) {
        this.response = response;
    }

    public String getResponse() {
        return response;
    }
}