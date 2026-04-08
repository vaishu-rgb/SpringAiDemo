package com.ai.SpringAiDemo;

import com.ai.SpringAiDemo.dto.PexelsResponse;
import com.ai.SpringAiDemo.dto.PhotoResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class StockPhotoService {

    @Value("${pexels.api.key}")
    private String apiKey;

    private final RestTemplate restTemplate = new RestTemplate();

    public List<PhotoResponse> searchPhotos(String query) {

        String url = "https://api.pexels.com/v1/search?query=" + query + "&per_page=5";

        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", apiKey);

        HttpEntity<String> entity = new HttpEntity<>(headers);

        ResponseEntity<PexelsResponse> response =
                restTemplate.exchange(
                        url,
                        HttpMethod.GET,
                        entity,
                        PexelsResponse.class
                );

        PexelsResponse body = response.getBody();

        return body.getPhotos()
                .stream()
                .map(photo -> new PhotoResponse(
                        photo.getPhotographer(),
                        photo.getSrc().getMedium()
                ))
                .toList();
    }
}