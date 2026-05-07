package com.moviebooking.smart_movie_booking_system.controller;

import com.moviebooking.smart_movie_booking_system.dto.AuthResponse;
import com.moviebooking.smart_movie_booking_system.dto.LoginRequest;
import com.moviebooking.smart_movie_booking_system.entity.User;
import com.moviebooking.smart_movie_booking_system.repository.UserRepository;
import com.moviebooking.smart_movie_booking_system.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request) {
        // authenticate & generate token
        String token = authService.authenticate(request.getEmail(), request.getPassword());

        // fetch user details
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found after auth"));

        // return token + role + name
        return ResponseEntity.ok(new AuthResponse(token, user.getRole(), user.getName()));
    }
}