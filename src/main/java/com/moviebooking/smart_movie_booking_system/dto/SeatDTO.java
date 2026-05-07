package com.moviebooking.smart_movie_booking_system.dto;

public class SeatDTO {
    private Long id;
    private String seatNumber;
    private String status;

    public SeatDTO() {}

    public SeatDTO(Long id, String seatNumber, String status) {
        this.id = id;
        this.seatNumber = seatNumber;
        this.status = status;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getSeatNumber() { return seatNumber; }
    public void setSeatNumber(String seatNumber) { this.seatNumber = seatNumber; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}