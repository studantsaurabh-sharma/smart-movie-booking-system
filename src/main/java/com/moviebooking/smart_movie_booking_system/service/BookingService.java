package com.moviebooking.smart_movie_booking_system.service;

import com.moviebooking.smart_movie_booking_system.dto.BookingRequestDTO;
import com.moviebooking.smart_movie_booking_system.dto.BookingResponseDTO;
import com.moviebooking.smart_movie_booking_system.dto.PaymentDTO;
import com.moviebooking.smart_movie_booking_system.dto.TicketDTO;

public interface BookingService {
    BookingResponseDTO createBooking(BookingRequestDTO request, String userEmail);
    BookingResponseDTO confirmPayment(Long bookingId, PaymentDTO paymentDTO);
    BookingResponseDTO cancelBooking(Long bookingId, String userEmail);
    void releaseExpiredLocks();
    TicketDTO generateTicket(Long bookingId);
}