package com.moviebooking.smart_movie_booking_system.service.impl;

import com.moviebooking.smart_movie_booking_system.dto.BookingRequestDTO;
import com.moviebooking.smart_movie_booking_system.dto.BookingResponseDTO;
import com.moviebooking.smart_movie_booking_system.dto.PaymentDTO;
import com.moviebooking.smart_movie_booking_system.dto.TicketDTO;
import com.moviebooking.smart_movie_booking_system.entity.*;
import com.moviebooking.smart_movie_booking_system.enumeration.BookingStatus;
import com.moviebooking.smart_movie_booking_system.enumeration.SeatStatus;
import com.moviebooking.smart_movie_booking_system.repository.*;
import com.moviebooking.smart_movie_booking_system.service.BookingService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookingServiceImpl implements BookingService {

    @Autowired private BookingRepository bookingRepository;
    @Autowired private UserRepository userRepository;
    @Autowired private ShowRepository showRepository;
    @Autowired private SeatRepository seatRepository;

    @Override
    @Transactional
    public BookingResponseDTO createBooking(BookingRequestDTO request, String userEmail) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Show show = showRepository.findById(request.getShowId())
                .orElseThrow(() -> new RuntimeException("Show not found"));
        List<Seat> seats = seatRepository.findAllById(request.getSeatIds());

        for (Seat seat : seats) {
            if (seat.getStatus() != SeatStatus.AVAILABLE) {
                throw new RuntimeException("Seat " + seat.getSeatNumber() + " is not available");
            }
        }

        for (Seat seat : seats) {
            seat.setStatus(SeatStatus.LOCKED);
            seat.setLockedAt(LocalDateTime.now());
        }
        seatRepository.saveAll(seats);

        double totalPrice = show.getPrice() * seats.size();
        Booking booking = new Booking(user, show, seats, totalPrice);
        booking.setStatus(BookingStatus.PENDING);
        Booking saved = bookingRepository.save(booking);

        return convertToResponse(saved);
    }

    @Override
    @Transactional
    public BookingResponseDTO confirmPayment(Long bookingId, PaymentDTO paymentDTO) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));
        if (booking.getStatus() != BookingStatus.PENDING) {
            throw new RuntimeException("Booking already confirmed or cancelled");
        }

        booking.setStatus(BookingStatus.CONFIRMED);
        booking.setPaymentTime(LocalDateTime.now());

        for (Seat seat : booking.getSeats()) {
            seat.setStatus(SeatStatus.BOOKED);
            seat.setLockedAt(null);
        }
        seatRepository.saveAll(booking.getSeats());

        Booking updated = bookingRepository.save(booking);
        return convertToResponse(updated);
    }

    @Override
    @Transactional
    public BookingResponseDTO cancelBooking(Long bookingId, String userEmail) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        if (!booking.getUser().getEmail().equals(userEmail)) {
            throw new RuntimeException("You can only cancel your own bookings");
        }

        if (booking.getStatus() != BookingStatus.CONFIRMED) {
            throw new RuntimeException("Only confirmed bookings can be cancelled");
        }

        booking.setStatus(BookingStatus.CANCELLED);

        for (Seat seat : booking.getSeats()) {
            seat.setStatus(SeatStatus.AVAILABLE);
            seat.setLockedAt(null);
        }
        seatRepository.saveAll(booking.getSeats());

        Booking updated = bookingRepository.save(booking);
        return convertToResponse(updated);
    }

    @Override
    public TicketDTO generateTicket(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        if (booking.getStatus() != BookingStatus.CONFIRMED) {
            throw new RuntimeException("Ticket can only be generated for confirmed bookings");
        }

        Show show = booking.getShow();
        List<String> seatNumbers = booking.getSeats().stream()
                .map(Seat::getSeatNumber)
                .collect(Collectors.toList());

        String ticketNumber = "TKT" + bookingId + System.currentTimeMillis();

        return new TicketDTO(
                booking.getId(),
                show.getMovie().getTitle(),
                show.getScreen().getTheatre().getName(),
                show.getScreen().getScreenName(),
                show.getStartTime(),
                seatNumbers,
                booking.getTotalPrice(),
                booking.getStatus().toString(),
                booking.getBookingTime(),
                ticketNumber
        );
    }

    @Override
    @Scheduled(fixedRate = 300000)
    public void releaseExpiredLocks() {
        LocalDateTime expiry = LocalDateTime.now().minusMinutes(10);
        List<Seat> expiredSeats = seatRepository.findByStatusAndLockedAtBefore(SeatStatus.LOCKED, expiry);
        for (Seat seat : expiredSeats) {
            seat.setStatus(SeatStatus.AVAILABLE);
            seat.setLockedAt(null);
        }
        seatRepository.saveAll(expiredSeats);

        List<Booking> pendingBookings = bookingRepository.findByStatusAndBookingTimeBefore(BookingStatus.PENDING, expiry);
        for (Booking booking : pendingBookings) {
            booking.setStatus(BookingStatus.CANCELLED);
        }
        bookingRepository.saveAll(pendingBookings);

        System.out.println("Scheduled job executed: Released " + expiredSeats.size() + " seats, cancelled " + pendingBookings.size() + " pending bookings.");
    }

    private BookingResponseDTO convertToResponse(Booking booking) {
        Show show = booking.getShow();
        List<String> seatNumbers = booking.getSeats().stream()
                .map(Seat::getSeatNumber)
                .collect(Collectors.toList());
        return new BookingResponseDTO(
                booking.getId(),
                show.getMovie().getTitle(),
                show.getScreen().getTheatre().getName(),
                show.getScreen().getScreenName(),
                show.getStartTime(),
                seatNumbers,
                booking.getTotalPrice(),
                booking.getStatus(),
                booking.getBookingTime()
        );
    }
}