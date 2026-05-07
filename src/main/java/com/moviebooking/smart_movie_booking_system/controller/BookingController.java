package com.moviebooking.smart_movie_booking_system.controller;
import com.moviebooking.smart_movie_booking_system.dto.TicketDTO;
import com.moviebooking.smart_movie_booking_system.dto.BookingRequestDTO;
import com.moviebooking.smart_movie_booking_system.dto.BookingResponseDTO;
import com.moviebooking.smart_movie_booking_system.dto.PaymentDTO;
import com.moviebooking.smart_movie_booking_system.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @PostMapping("/create")
    public ResponseEntity<?> createBooking(@RequestBody BookingRequestDTO request, Authentication auth) {
        try {
            String email = auth.getName();
            BookingResponseDTO response = bookingService.createBooking(request, email);
            return new ResponseEntity<>(response, HttpStatus.CREATED);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/pay/{bookingId}")
    public ResponseEntity<?> payForBooking(@PathVariable Long bookingId, @RequestBody PaymentDTO paymentDTO) {
        try {
            BookingResponseDTO response = bookingService.confirmPayment(bookingId, paymentDTO);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/cancel/{bookingId}")
    public ResponseEntity<?> cancelBooking(@PathVariable Long bookingId, Authentication authentication) {
        try {
            String email = authentication.getName();
            BookingResponseDTO response = bookingService.cancelBooking(bookingId, email);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    @GetMapping("/ticket/{bookingId}")
    public ResponseEntity<?> getTicket(@PathVariable Long bookingId) {
        try {
            TicketDTO ticket = bookingService.generateTicket(bookingId);
            return ResponseEntity.ok(ticket);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}