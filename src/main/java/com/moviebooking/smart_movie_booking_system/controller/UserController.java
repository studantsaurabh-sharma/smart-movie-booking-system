package com.moviebooking.smart_movie_booking_system.controller;

import com.moviebooking.smart_movie_booking_system.dto.BookingHistoryDTO;
import com.moviebooking.smart_movie_booking_system.entity.User;
import com.moviebooking.smart_movie_booking_system.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public ResponseEntity<User> register(@RequestBody User user) {
        User registeredUser = userService.register(user);
        return new ResponseEntity<>(registeredUser, HttpStatus.CREATED);
    }

    @GetMapping("/test")
    public ResponseEntity<String> testJwt() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        return ResponseEntity.ok("JWT is working! Authenticated user: " + email);
    }

    // ✅ New: Get logged-in user's booking history
    @GetMapping("/bookings")
    public ResponseEntity<List<BookingHistoryDTO>> getUserBookings(Authentication authentication) {
        String email = authentication.getName();
        List<BookingHistoryDTO> bookings = userService.getUserBookings(email);
        return ResponseEntity.ok(bookings);
    }
}