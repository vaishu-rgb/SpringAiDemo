package com.ai.SpringAiDemo;

import com.ai.SpringAiDemo.dto.AIResponse;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/ai")
@CrossOrigin
public class QnAController {

    private final QnAService qnAService;

    public QnAController(QnAService qnAService) {
        this.qnAService = qnAService;
    }

    @GetMapping("/ask")
    public AIResponse ask(@RequestParam String question) {
        return new AIResponse(qnAService.askQuestion(question));
    }
}