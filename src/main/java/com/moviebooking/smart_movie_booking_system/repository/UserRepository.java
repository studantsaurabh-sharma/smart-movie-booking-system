package com.moviebooking.smart_movie_booking_system.repository;

import com.moviebooking.smart_movie_booking_system.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);

    // ✅ New method for admin stats
    long count();

    // findAll() already available from JpaRepository
}