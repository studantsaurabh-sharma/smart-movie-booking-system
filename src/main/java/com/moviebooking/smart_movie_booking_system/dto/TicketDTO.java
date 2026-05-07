package com.moviebooking.smart_movie_booking_system.dto;

import java.time.LocalDateTime;
import java.util.List;

public class TicketDTO {
    private Long bookingId;
    private String movieTitle;
    private String theatreName;
    private String screenName;
    private LocalDateTime showTime;
    private List<String> seatNumbers;
    private Double totalPrice;
    private String status;
    private LocalDateTime bookingTime;
    private String ticketNumber;

    public TicketDTO() {}

    public TicketDTO(Long bookingId, String movieTitle, String theatreName, String screenName,
                     LocalDateTime showTime, List<String> seatNumbers, Double totalPrice,
                     String status, LocalDateTime bookingTime, String ticketNumber) {
        this.bookingId = bookingId;
        this.movieTitle = movieTitle;
        this.theatreName = theatreName;
        this.screenName = screenName;
        this.showTime = showTime;
        this.seatNumbers = seatNumbers;
        this.totalPrice = totalPrice;
        this.status = status;
        this.bookingTime = bookingTime;
        this.ticketNumber = ticketNumber;
    }

    // Getters and Setters
    public Long getBookingId() { return bookingId; }
    public void setBookingId(Long bookingId) { this.bookingId = bookingId; }
    public String getMovieTitle() { return movieTitle; }
    public void setMovieTitle(String movieTitle) { this.movieTitle = movieTitle; }
    public String getTheatreName() { return theatreName; }
    public void setTheatreName(String theatreName) { this.theatreName = theatreName; }
    public String getScreenName() { return screenName; }
    public void setScreenName(String screenName) { this.screenName = screenName; }
    public LocalDateTime getShowTime() { return showTime; }
    public void setShowTime(LocalDateTime showTime) { this.showTime = showTime; }
    public List<String> getSeatNumbers() { return seatNumbers; }
    public void setSeatNumbers(List<String> seatNumbers) { this.seatNumbers = seatNumbers; }
    public Double getTotalPrice() { return totalPrice; }
    public void setTotalPrice(Double totalPrice) { this.totalPrice = totalPrice; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public LocalDateTime getBookingTime() { return bookingTime; }
    public void setBookingTime(LocalDateTime bookingTime) { this.bookingTime = bookingTime; }
    public String getTicketNumber() { return ticketNumber; }
    public void setTicketNumber(String ticketNumber) { this.ticketNumber = ticketNumber; }
}