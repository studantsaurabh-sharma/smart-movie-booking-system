package com.moviebooking.smart_movie_booking_system.service;

import com.moviebooking.smart_movie_booking_system.entity.Seat;
import java.util.List;

public interface SeatService {
    void generateSeatsForScreen(Long screenId, int totalSeats);
    List<Seat> getSeatsByScreen(Long screenId);
}