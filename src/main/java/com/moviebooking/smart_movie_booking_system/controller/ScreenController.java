package com.moviebooking.smart_movie_booking_system.controller;

import com.moviebooking.smart_movie_booking_system.dto.ScreenRequestDTO;
import com.moviebooking.smart_movie_booking_system.dto.ScreenResponseDTO;
import com.moviebooking.smart_movie_booking_system.service.ScreenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/screens")
public class ScreenController {

    @Autowired
    private ScreenService screenService;

    // Public – anyone can view screens of a theatre
    @GetMapping("/theatre/{theatreId}")
    public ResponseEntity<List<ScreenResponseDTO>> getScreensByTheatre(@PathVariable Long theatreId) {
        return ResponseEntity.ok(screenService.getScreensByTheatre(theatreId));
    }

    // Admin only – add screen
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ScreenResponseDTO> addScreen(@RequestBody ScreenRequestDTO request) {
        ScreenResponseDTO response = screenService.addScreen(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
}