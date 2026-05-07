package com.moviebooking.smart_movie_booking_system.dto;

import com.moviebooking.smart_movie_booking_system.enumeration.BookingStatus;
import java.time.LocalDateTime;
import java.util.List;

public class BookingResponseDTO {
    private Long bookingId;
    private String movieTitle;
    private String theatreName;
    private String screenName;
    private LocalDateTime showTime;
    private List<String> seatNumbers;
    private Double totalPrice;
    private BookingStatus status;
    private LocalDateTime bookingTime;

    // constructor, getters, setters
    public BookingResponseDTO() {}
    public BookingResponseDTO(Long bookingId, String movieTitle, String theatreName, String screenName,
                              LocalDateTime showTime, List<String> seatNumbers, Double totalPrice,
                              BookingStatus status, LocalDateTime bookingTime) {
        this.bookingId = bookingId;
        this.movieTitle = movieTitle;
        this.theatreName = theatreName;
        this.screenName = screenName;
        this.showTime = showTime;
        this.seatNumbers = seatNumbers;
        this.totalPrice = totalPrice;
        this.status = status;
        this.bookingTime = bookingTime;
    }
    // getters & setters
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
    public BookingStatus getStatus() { return status; }
    public void setStatus(BookingStatus status) { this.status = status; }
    public LocalDateTime getBookingTime() { return bookingTime; }
    public void setBookingTime(LocalDateTime bookingTime) { this.bookingTime = bookingTime; }
}