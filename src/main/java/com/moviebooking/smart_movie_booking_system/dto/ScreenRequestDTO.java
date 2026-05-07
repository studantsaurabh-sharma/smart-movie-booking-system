package com.moviebooking.smart_movie_booking_system.dto;

public class ScreenRequestDTO {
    private String screenName;
    private Integer totalSeats;
    private Long theatreId;  // which theatre

    public String getScreenName() { return screenName; }
    public void setScreenName(String screenName) { this.screenName = screenName; }
    public Integer getTotalSeats() { return totalSeats; }
    public void setTotalSeats(Integer totalSeats) { this.totalSeats = totalSeats; }
    public Long getTheatreId() { return theatreId; }
    public void setTheatreId(Long theatreId) { this.theatreId = theatreId; }
}