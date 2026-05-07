package com.moviebooking.smart_movie_booking_system.dto;

import java.time.LocalDateTime;

public class ShowResponseDTO {
    private Long id;
    private String movieTitle;
    private String screenName;
    private Long screenId;          // ✅ new field
    private Long theatreId;
    private String theatreName;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Double price;

    // Default constructor
    public ShowResponseDTO() {}

    // Constructor with all fields (including screenId)
    public ShowResponseDTO(Long id, String movieTitle, String screenName, Long screenId,
                           Long theatreId, String theatreName, LocalDateTime startTime,
                           LocalDateTime endTime, Double price) {
        this.id = id;
        this.movieTitle = movieTitle;
        this.screenName = screenName;
        this.screenId = screenId;
        this.theatreId = theatreId;
        this.theatreName = theatreName;
        this.startTime = startTime;
        this.endTime = endTime;
        this.price = price;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getMovieTitle() { return movieTitle; }
    public void setMovieTitle(String movieTitle) { this.movieTitle = movieTitle; }

    public String getScreenName() { return screenName; }
    public void setScreenName(String screenName) { this.screenName = screenName; }

    public Long getScreenId() { return screenId; }
    public void setScreenId(Long screenId) { this.screenId = screenId; }

    public Long getTheatreId() { return theatreId; }
    public void setTheatreId(Long theatreId) { this.theatreId = theatreId; }

    public String getTheatreName() { return theatreName; }
    public void setTheatreName(String theatreName) { this.theatreName = theatreName; }

    public LocalDateTime getStartTime() { return startTime; }
    public void setStartTime(LocalDateTime startTime) { this.startTime = startTime; }

    public LocalDateTime getEndTime() { return endTime; }
    public void setEndTime(LocalDateTime endTime) { this.endTime = endTime; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }
}