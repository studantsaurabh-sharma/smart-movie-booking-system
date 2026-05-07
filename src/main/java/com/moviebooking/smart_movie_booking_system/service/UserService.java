package com.moviebooking.smart_movie_booking_system.service;

import com.moviebooking.smart_movie_booking_system.dto.BookingHistoryDTO;
import com.moviebooking.smart_movie_booking_system.entity.User;
import java.util.List;

public interface UserService {
    User register(User user);
    List<BookingHistoryDTO> getUserBookings(String email);  // ✅ email se fetch karta hai
}