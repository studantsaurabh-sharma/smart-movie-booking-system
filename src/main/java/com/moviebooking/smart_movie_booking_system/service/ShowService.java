package com.moviebooking.smart_movie_booking_system.service;

import com.moviebooking.smart_movie_booking_system.dto.ShowRequestDTO;
import com.moviebooking.smart_movie_booking_system.dto.ShowResponseDTO;
import java.util.List;

public interface ShowService {
    ShowResponseDTO addShow(ShowRequestDTO request);
    List<ShowResponseDTO> getAllShows();
    ShowResponseDTO getShowById(Long id);
    List<ShowResponseDTO> getShowsByMovie(Long movieId);
    List<ShowResponseDTO> getShowsByScreen(Long screenId);
    void deleteShow(Long id);
}