package com.moviebooking.smart_movie_booking_system.dto;

import java.time.LocalDateTime;

public class BookingAdminDTO {
    private Long id;
    private String userName;
    private String userEmail;
    private String movieTitle;
    private LocalDateTime showTime;
    private String seats;
    private double totalPrice;
    private String status;
    private LocalDateTime bookingTime;

    public BookingAdminDTO(Long id, String userName, String userEmail, String movieTitle,
                           LocalDateTime showTime, String seats, double totalPrice,
                           String status, LocalDateTime bookingTime) {
        this.id = id;
        this.userName = userName;
        this.userEmail = userEmail;
        this.movieTitle = movieTitle;
        this.showTime = showTime;
        this.seats = seats;
        this.totalPrice = totalPrice;
        this.status = status;
        this.bookingTime = bookingTime;
    }

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }
    public String getUserEmail() { return userEmail; }
    public void setUserEmail(String userEmail) { this.userEmail = userEmail; }
    public String getMovieTitle() { return movieTitle; }
    public void setMovieTitle(String movieTitle) { this.movieTitle = movieTitle; }
    public LocalDateTime getShowTime() { return showTime; }
    public void setShowTime(LocalDateTime showTime) { this.showTime = showTime; }
    public String getSeats() { return seats; }
    public void setSeats(String seats) { this.seats = seats; }
    public double getTotalPrice() { return totalPrice; }
    public void setTotalPrice(double totalPrice) { this.totalPrice = totalPrice; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public LocalDateTime getBookingTime() { return bookingTime; }
    public void setBookingTime(LocalDateTime bookingTime) { this.bookingTime = bookingTime; }
}