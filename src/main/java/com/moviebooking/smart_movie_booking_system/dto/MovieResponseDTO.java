package com.moviebooking.smart_movie_booking_system.dto;

import java.time.LocalDateTime;

public class MovieResponseDTO {
    private Long id;
    private String title;
    private String genre;
    private String language;
    private Integer duration;
    private String description;
    private LocalDateTime createdAt;

    // Constructors
    public MovieResponseDTO() {}

    public MovieResponseDTO(Long id, String title, String genre, String language, Integer duration, String description, LocalDateTime createdAt) {
        this.id = id;
        this.title = title;
        this.genre = genre;
        this.language = language;
        this.duration = duration;
        this.description = description;
        this.createdAt = createdAt;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }

    public String getLanguage() { return language; }
    public void setLanguage(String language) { this.language = language; }

    public Integer getDuration() { return duration; }
    public void setDuration(Integer duration) { this.duration = duration; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}