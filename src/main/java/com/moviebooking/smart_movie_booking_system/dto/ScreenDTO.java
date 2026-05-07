package com.moviebooking.smart_movie_booking_system.dto;

public class ScreenDTO {
    private Long id;
    private String screenName;
    private Integer totalSeats;

    // constructors, getters, setters
    public ScreenDTO() {}
    public ScreenDTO(Long id, String screenName, Integer totalSeats) {
        this.id = id; this.screenName = screenName; this.totalSeats = totalSeats;
    }
    // getters & setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getScreenName() { return screenName; }
    public void setScreenName(String screenName) { this.screenName = screenName; }
    public Integer getTotalSeats() { return totalSeats; }
    public void setTotalSeats(Integer totalSeats) { this.totalSeats = totalSeats; }
}