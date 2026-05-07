package com.moviebooking.smart_movie_booking_system.service.impl;

import com.moviebooking.smart_movie_booking_system.dto.ShowRequestDTO;
import com.moviebooking.smart_movie_booking_system.dto.ShowResponseDTO;
import com.moviebooking.smart_movie_booking_system.entity.Movie;
import com.moviebooking.smart_movie_booking_system.entity.Screen;
import com.moviebooking.smart_movie_booking_system.entity.Show;
import com.moviebooking.smart_movie_booking_system.repository.MovieRepository;
import com.moviebooking.smart_movie_booking_system.repository.ScreenRepository;
import com.moviebooking.smart_movie_booking_system.repository.ShowRepository;
import com.moviebooking.smart_movie_booking_system.service.ShowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ShowServiceImpl implements ShowService {

    @Autowired private ShowRepository showRepository;
    @Autowired private MovieRepository movieRepository;
    @Autowired private ScreenRepository screenRepository;

    @Override
    public ShowResponseDTO addShow(ShowRequestDTO request) {
        Movie movie = movieRepository.findById(request.getMovieId())
                .orElseThrow(() -> new RuntimeException("Movie not found"));
        Screen screen = screenRepository.findById(request.getScreenId())
                .orElseThrow(() -> new RuntimeException("Screen not found"));
        Show show = new Show(movie, screen, request.getStartTime(), request.getEndTime(), request.getPrice());
        Show saved = showRepository.save(show);
        return convertToDTO(saved);
    }

    @Override
    public List<ShowResponseDTO> getAllShows() {
        return showRepository.findAll().stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    @Override
    public ShowResponseDTO getShowById(Long id) {
        Show show = showRepository.findById(id).orElseThrow(() -> new RuntimeException("Show not found"));
        return convertToDTO(show);
    }

    @Override
    public List<ShowResponseDTO> getShowsByMovie(Long movieId) {
        return showRepository.findByMovieId(movieId).stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    @Override
    public List<ShowResponseDTO> getShowsByScreen(Long screenId) {
        return showRepository.findByScreenId(screenId).stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    @Override
    public void deleteShow(Long id) {
        showRepository.deleteById(id);
    }

    private ShowResponseDTO convertToDTO(Show show) {
        return new ShowResponseDTO(
                show.getId(),
                show.getMovie().getTitle(),
                show.getScreen().getScreenName(),
                show.getScreen().getTheatre().getId(),
                show.getScreen().getId(),
                show.getScreen().getTheatre().getName(),
                show.getStartTime(),
                show.getEndTime(),
                show.getPrice()
        );
    }
}