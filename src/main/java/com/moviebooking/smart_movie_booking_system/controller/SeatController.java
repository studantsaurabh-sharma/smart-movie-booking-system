package com.moviebooking.smart_movie_booking_system.controller;

import com.moviebooking.smart_movie_booking_system.dto.SeatDTO;
import com.moviebooking.smart_movie_booking_system.entity.Seat;
import com.moviebooking.smart_movie_booking_system.service.SeatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/seats")
public class SeatController {

    @Autowired
    private SeatService seatService;

    // Public: view seats of a screen (returns DTO to avoid recursion)
    @GetMapping("/screen/{screenId}")
    public ResponseEntity<List<SeatDTO>> getSeatsByScreen(@PathVariable Long screenId) {
        List<Seat> seats = seatService.getSeatsByScreen(screenId);
        List<SeatDTO> seatDTOS = seats.stream()
                .map(seat -> new SeatDTO(seat.getId(), seat.getSeatNumber(), seat.getStatus().toString()))
                .collect(Collectors.toList());
        return ResponseEntity.ok(seatDTOS);
    }

    // Admin only: generate seats for a screen
    @PostMapping("/generate/{screenId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> generateSeats(@PathVariable Long screenId, @RequestBody Map<String, Integer> request) {
        int totalSeats = request.get("totalSeats");
        seatService.generateSeatsForScreen(screenId, totalSeats);
        return ResponseEntity.ok("Generated " + totalSeats + " seats for screen " + screenId);
    }
}