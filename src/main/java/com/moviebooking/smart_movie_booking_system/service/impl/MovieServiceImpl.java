package com.moviebooking.smart_movie_booking_system.service.impl;

import com.moviebooking.smart_movie_booking_system.dto.MovieRequestDTO;
import com.moviebooking.smart_movie_booking_system.dto.MovieResponseDTO;
import com.moviebooking.smart_movie_booking_system.entity.Movie;
import com.moviebooking.smart_movie_booking_system.repository.MovieRepository;
import com.moviebooking.smart_movie_booking_system.service.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class MovieServiceImpl implements MovieService {

    @Autowired
    private MovieRepository movieRepository;

    @Override
    public MovieResponseDTO addMovie(MovieRequestDTO request) {
        Movie movie = new Movie(
                request.getTitle(),
                request.getGenre(),
                request.getLanguage(),
                request.getDuration(),
                request.getDescription()
        );
        Movie saved = movieRepository.save(movie);
        return convertToResponse(saved);
    }

    @Override
    public List<MovieResponseDTO> getAllMovies() {
        return movieRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public MovieResponseDTO getMovieById(Long id) {
        Movie movie = movieRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Movie not found with id: " + id));
        return convertToResponse(movie);
    }

    @Override
    public MovieResponseDTO updateMovie(Long id, MovieRequestDTO request) {
        Movie movie = movieRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Movie not found with id: " + id));
        movie.setTitle(request.getTitle());
        movie.setGenre(request.getGenre());
        movie.setLanguage(request.getLanguage());
        movie.setDuration(request.getDuration());
        movie.setDescription(request.getDescription());
        Movie updated = movieRepository.save(movie);
        return convertToResponse(updated);
    }

    @Override
    public void deleteMovie(Long id) {
        if (!movieRepository.existsById(id)) {
            throw new RuntimeException("Movie not found with id: " + id);
        }
        movieRepository.deleteById(id);
    }

    private MovieResponseDTO convertToResponse(Movie movie) {
        return new MovieResponseDTO(
                movie.getId(),
                movie.getTitle(),
                movie.getGenre(),
                movie.getLanguage(),
                movie.getDuration(),
                movie.getDescription(),
                movie.getCreatedAt()
        );
    }
}