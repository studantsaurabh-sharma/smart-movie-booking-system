package com.moviebooking.smart_movie_booking_system.dto;

import java.util.List;

public class BookingRequestDTO {
    private Long showId;
    private List<Long> seatIds;

    public Long getShowId() { return showId; }
    public void setShowId(Long showId) { this.showId = showId; }
    public List<Long> getSeatIds() { return seatIds; }
    public void setSeatIds(List<Long> seatIds) { this.seatIds = seatIds; }
}