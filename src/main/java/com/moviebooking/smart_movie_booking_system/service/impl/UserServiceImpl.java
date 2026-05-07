package com.moviebooking.smart_movie_booking_system.service.impl;

import com.moviebooking.smart_movie_booking_system.dto.BookingHistoryDTO;
import com.moviebooking.smart_movie_booking_system.entity.Booking;
import com.moviebooking.smart_movie_booking_system.entity.User;
import com.moviebooking.smart_movie_booking_system.repository.BookingRepository;
import com.moviebooking.smart_movie_booking_system.repository.UserRepository;
import com.moviebooking.smart_movie_booking_system.service.UserService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final BookingRepository bookingRepository;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository,
                           BookingRepository bookingRepository,
                           PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.bookingRepository = bookingRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public User register(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole("USER");
        return userRepository.save(user);
    }

    @Override
    public List<BookingHistoryDTO> getUserBookings(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        // ✅ Using correct method: findByUserId
        List<Booking> bookings = bookingRepository.findByUserId(user.getId());
        return bookings.stream().map(booking -> {
            BookingHistoryDTO dto = new BookingHistoryDTO();
            dto.setId(booking.getId());
            dto.setMovieTitle(booking.getShow().getMovie().getTitle());
            dto.setShowTime(booking.getShow().getStartTime());
            dto.setSeatNumbers(booking.getSeats().stream()
                    .map(seat -> seat.getSeatNumber())
                    .collect(Collectors.toList()));
            dto.setTotalPrice(booking.getTotalPrice());
            dto.setStatus(booking.getStatus().toString());
            dto.setBookingTime(booking.getBookingTime());
            return dto;
        }).collect(Collectors.toList());
    }
}