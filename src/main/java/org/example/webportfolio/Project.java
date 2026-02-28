package org.example.webportfolio;


// 1. THE MODEL: A simple container for data
public class Project {
    private String title;
    private String description;
    private String imageUrl;

    public Project(String title, String description, String imageUrl) {
        this.title = title;
        this.description = description;
        this.imageUrl = imageUrl;
    }

    // Getters are required for the View to access data
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getImageUrl() { return imageUrl; }
}