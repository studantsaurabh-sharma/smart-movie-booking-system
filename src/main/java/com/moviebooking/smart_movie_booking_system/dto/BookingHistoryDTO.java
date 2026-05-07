package com.moviebooking.smart_movie_booking_system.dto;

import java.time.LocalDateTime;
import java.util.List;

public class BookingHistoryDTO {
    private Long id;
    private String movieTitle;
    private LocalDateTime showTime;
    private List<String> seatNumbers;
    private double totalPrice;
    private String status;
    private LocalDateTime bookingTime;

    // ✅ Constructors
    public BookingHistoryDTO() {}

    public BookingHistoryDTO(Long id, String movieTitle, LocalDateTime showTime,
                             List<String> seatNumbers, double totalPrice,
                             String status, LocalDateTime bookingTime) {
        this.id = id;
        this.movieTitle = movieTitle;
        this.showTime = showTime;
        this.seatNumbers = seatNumbers;
        this.totalPrice = totalPrice;
        this.status = status;
        this.bookingTime = bookingTime;
    }

    // ✅ Getters and Setters (mandatory)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getMovieTitle() { return movieTitle; }
    public void setMovieTitle(String movieTitle) { this.movieTitle = movieTitle; }
    public LocalDateTime getShowTime() { return showTime; }
    public void setShowTime(LocalDateTime showTime) { this.showTime = showTime; }
    public List<String> getSeatNumbers() { return seatNumbers; }
    public void setSeatNumbers(List<String> seatNumbers) { this.seatNumbers = seatNumbers; }
    public double getTotalPrice() { return totalPrice; }
    public void setTotalPrice(double totalPrice) { this.totalPrice = totalPrice; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public LocalDateTime getBookingTime() { return bookingTime; }
    public void setBookingTime(LocalDateTime bookingTime) { this.bookingTime = bookingTime; }
}