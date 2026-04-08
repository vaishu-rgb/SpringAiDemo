package com.ai.SpringAiDemo;

import com.ai.SpringAiDemo.dto.AIResponse;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/recipe")
@CrossOrigin
public class RecipeController {

    private final RecipeService recipeService;

    public RecipeController(RecipeService recipeService) {
        this.recipeService = recipeService;
    }

    @GetMapping("/generate")
    public AIResponse generate(@RequestParam String ingredients) {
        return new AIResponse(recipeService.generateRecipe(ingredients));
    }
}