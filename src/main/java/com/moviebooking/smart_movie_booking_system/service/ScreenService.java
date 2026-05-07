package com.moviebooking.smart_movie_booking_system.service;

import com.moviebooking.smart_movie_booking_system.dto.ScreenRequestDTO;
import com.moviebooking.smart_movie_booking_system.dto.ScreenResponseDTO;
import java.util.List;

public interface ScreenService {
    ScreenResponseDTO addScreen(ScreenRequestDTO request);
    List<ScreenResponseDTO> getScreensByTheatre(Long theatreId);
}