package com.moviebooking.smart_movie_booking_system.service;

import com.moviebooking.smart_movie_booking_system.dto.MovieRequestDTO;
import com.moviebooking.smart_movie_booking_system.dto.MovieResponseDTO;
import java.util.List;

public interface MovieService {
    MovieResponseDTO addMovie(MovieRequestDTO request);
    List<MovieResponseDTO> getAllMovies();
    MovieResponseDTO getMovieById(Long id);
    MovieResponseDTO updateMovie(Long id, MovieRequestDTO request);
    void deleteMovie(Long id);
}