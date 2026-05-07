package com.moviebooking.smart_movie_booking_system.repository;

import com.moviebooking.smart_movie_booking_system.entity.Seat;
import com.moviebooking.smart_movie_booking_system.enumeration.SeatStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface SeatRepository extends JpaRepository<Seat, Long> {

    // Get all seats of a screen
    List<Seat> findByScreenId(Long screenId);

    // Get seats by screen and status (e.g., AVAILABLE, LOCKED, BOOKED)
    List<Seat> findByScreenIdAndStatus(Long screenId, SeatStatus status);

    // ✅ For seat locking expiry – find locked seats older than given time
    List<Seat> findByStatusAndLockedAtBefore(SeatStatus status, LocalDateTime time);
}