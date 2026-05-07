package com.moviebooking.smart_movie_booking_system.service;

import com.moviebooking.smart_movie_booking_system.dto.TheatreRequestDTO;
import com.moviebooking.smart_movie_booking_system.dto.TheatreResponseDTO;
import java.util.List;

public interface TheatreService {
    TheatreResponseDTO addTheatre(TheatreRequestDTO request);
    List<TheatreResponseDTO> getAllTheatres();
    TheatreResponseDTO getTheatreById(Long id);
    TheatreResponseDTO updateTheatre(Long id, TheatreRequestDTO request);
    void deleteTheatre(Long id);
}