package com.moviebooking.smart_movie_booking_system.service;

import com.moviebooking.smart_movie_booking_system.dto.*;
import java.util.List;

public interface AdminService {
    List<UserResponseDTO> getAllUsers();
    void deleteUser(Long userId);
    void changeUserRole(Long userId, String role);
    List<BookingAdminDTO> getAllBookings();
    void cancelBooking(Long bookingId);
    DashboardStatsDTO getDashboardStats();
}