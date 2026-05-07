package com.moviebooking.smart_movie_booking_system.repository;

import com.moviebooking.smart_movie_booking_system.entity.Screen;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ScreenRepository extends JpaRepository<Screen, Long> {
    // ✅ Custom method to find screens by theatre id
    List<Screen> findByTheatreId(Long theatreId);
}