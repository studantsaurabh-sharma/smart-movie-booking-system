package com.moviebooking.smart_movie_booking_system.service;

public interface AuthService {
    String authenticate(String email, String password);
}