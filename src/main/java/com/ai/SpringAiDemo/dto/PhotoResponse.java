package com.ai.SpringAiDemo.dto;

public class PhotoResponse {

    private String photographer;
    private String imageUrl;

    public PhotoResponse(String photographer, String imageUrl) {
        this.photographer = photographer;
        this.imageUrl = imageUrl;
    }

    public String getPhotographer() {
        return photographer;
    }

    public String getImageUrl() {
        return imageUrl;
    }
}