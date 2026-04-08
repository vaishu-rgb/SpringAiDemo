package com.ai.SpringAiDemo;

import com.ai.SpringAiDemo.dto.PhotoResponse;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/photos")
@CrossOrigin(origins = "http://localhost:5173")
public class StockPhotoController {

    private final StockPhotoService stockPhotoService;

    public StockPhotoController(StockPhotoService stockPhotoService) {
        this.stockPhotoService = stockPhotoService;
    }

    @GetMapping("/search")
    public List<PhotoResponse> search(@RequestParam String query) {
        return stockPhotoService.searchPhotos(query);
    }
}