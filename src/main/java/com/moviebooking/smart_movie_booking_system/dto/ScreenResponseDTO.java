package com.moviebooking.smart_movie_booking_system.dto;

public class ScreenResponseDTO {
    private Long id;
    private String screenName;
    private Integer totalSeats;
    private Long theatreId;

    public ScreenResponseDTO() {}
    public ScreenResponseDTO(Long id, String screenName, Integer totalSeats, Long theatreId) {
        this.id = id;
        this.screenName = screenName;
        this.totalSeats = totalSeats;
        this.theatreId = theatreId;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getScreenName() { return screenName; }
    public void setScreenName(String screenName) { this.screenName = screenName; }
    public Integer getTotalSeats() { return totalSeats; }
    public void setTotalSeats(Integer totalSeats) { this.totalSeats = totalSeats; }
    public Long getTheatreId() { return theatreId; }
    public void setTheatreId(Long theatreId) { this.theatreId = theatreId; }
}