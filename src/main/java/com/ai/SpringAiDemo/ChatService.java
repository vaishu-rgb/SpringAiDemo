package com.ai.SpringAiDemo;

import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.ollama.api.OllamaChatOptions;
import org.springframework.ai.ollama.api.OllamaModel;
import org.springframework.stereotype.Service;

@Service
public class ChatService {
    private final ChatModel chatModel;

    public ChatService(ChatModel chatModel) {
        this.chatModel = chatModel;
    }

    public String getResponse(String prompt) {
        return chatModel.call(prompt);
    }

    public String getResponseOptions(String prompt) {

        Prompt request = new Prompt(
                prompt,
                OllamaChatOptions.builder()
                        .temperature(0.4)
                        .build()
        );

        return chatModel.call(request)
                .getResult()
                .getOutput()
                .getText();}}