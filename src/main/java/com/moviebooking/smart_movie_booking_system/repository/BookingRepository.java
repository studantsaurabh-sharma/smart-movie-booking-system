package com.moviebooking.smart_movie_booking_system.repository;

import com.moviebooking.smart_movie_booking_system.entity.Booking;
import com.moviebooking.smart_movie_booking_system.enumeration.BookingStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.time.LocalDateTime;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findByUserId(Long userId);

    long countByUserId(Long userId);

    // ✅ For scheduled job – find pending bookings older than given time
    List<Booking> findByStatusAndBookingTimeBefore(BookingStatus status, LocalDateTime time);

    // ✅ Admin: get all bookings with user, show, movie details
    @Query("SELECT b FROM Booking b JOIN FETCH b.user JOIN FETCH b.show s JOIN FETCH s.movie")
    List<Booking> findAllWithUserAndShowAndMovie();

    // ✅ Sum total price for confirmed bookings
    @Query("SELECT COALESCE(SUM(b.totalPrice), 0) FROM Booking b WHERE b.status = :status")
    double sumTotalPriceByStatus(@Param("status") BookingStatus status);

    // ✅ Find top movie by booking count
    @Query("SELECT m.title FROM Booking b JOIN b.show s JOIN s.movie m GROUP BY m.title ORDER BY COUNT(b) DESC")
    String findTopMovie();
}