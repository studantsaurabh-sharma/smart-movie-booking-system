package com.moviebooking.smart_movie_booking_system.service.impl;

import com.moviebooking.smart_movie_booking_system.dto.*;
import com.moviebooking.smart_movie_booking_system.entity.*;
import com.moviebooking.smart_movie_booking_system.enumeration.BookingStatus;
import com.moviebooking.smart_movie_booking_system.enumeration.SeatStatus;
import com.moviebooking.smart_movie_booking_system.repository.*;
import com.moviebooking.smart_movie_booking_system.service.AdminService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AdminServiceImpl implements AdminService {

    private final UserRepository userRepository;
    private final BookingRepository bookingRepository;
    private final SeatRepository seatRepository;

    public AdminServiceImpl(UserRepository userRepository, BookingRepository bookingRepository,
                            SeatRepository seatRepository) {
        this.userRepository = userRepository;
        this.bookingRepository = bookingRepository;
        this.seatRepository = seatRepository;
    }

    @Override
    public List<UserResponseDTO> getAllUsers() {
        return userRepository.findAll().stream()
                .map(user -> new UserResponseDTO(
                        user.getId(),
                        user.getName(),
                        user.getEmail(),
                        user.getRole(),
                        bookingRepository.countByUserId(user.getId())
                ))
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void deleteUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        userRepository.delete(user);
    }

    @Override
    @Transactional
    public void changeUserRole(Long userId, String role) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        user.setRole(role);
        userRepository.save(user);
    }

    @Override
    public List<BookingAdminDTO> getAllBookings() {
        List<Booking> bookings = bookingRepository.findAllWithUserAndShowAndMovie();
        return bookings.stream().map(booking -> {
            Show show = booking.getShow();
            Movie movie = show.getMovie();
            User user = booking.getUser();
            String seatNumbers = booking.getSeats().stream()
                    .map(Seat::getSeatNumber)
                    .collect(Collectors.joining(", "));
            return new BookingAdminDTO(
                    booking.getId(),
                    user.getName(),
                    user.getEmail(),
                    movie.getTitle(),
                    show.getStartTime(),
                    seatNumbers,
                    booking.getTotalPrice(),
                    booking.getStatus().toString(),
                    booking.getBookingTime()
            );
        }).collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void cancelBooking(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));
        booking.setStatus(BookingStatus.CANCELLED);
        // release seats
        for (Seat seat : booking.getSeats()) {
            seat.setStatus(SeatStatus.AVAILABLE);
            seat.setLockedAt(null);
            seatRepository.save(seat);
        }
        bookingRepository.save(booking);
    }

    @Override
    public DashboardStatsDTO getDashboardStats() {
        long totalUsers = userRepository.count();
        long totalBookings = bookingRepository.count();
        double totalRevenue = bookingRepository.sumTotalPriceByStatus(BookingStatus.CONFIRMED);
        String topMovie = bookingRepository.findTopMovie();
        if (topMovie == null) topMovie = "N/A";
        return new DashboardStatsDTO(totalUsers, totalBookings, totalRevenue, topMovie);
    }
}