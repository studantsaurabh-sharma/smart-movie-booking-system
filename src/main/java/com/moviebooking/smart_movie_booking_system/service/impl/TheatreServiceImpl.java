package com.moviebooking.smart_movie_booking_system.service.impl;

import com.moviebooking.smart_movie_booking_system.dto.ScreenDTO;
import com.moviebooking.smart_movie_booking_system.dto.TheatreRequestDTO;
import com.moviebooking.smart_movie_booking_system.dto.TheatreResponseDTO;
import com.moviebooking.smart_movie_booking_system.entity.Theatre;
import com.moviebooking.smart_movie_booking_system.repository.TheatreRepository;
import com.moviebooking.smart_movie_booking_system.service.TheatreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TheatreServiceImpl implements TheatreService {

    @Autowired
    private TheatreRepository theatreRepository;

    @Override
    public TheatreResponseDTO addTheatre(TheatreRequestDTO request) {
        Theatre theatre = new Theatre(request.getName(), request.getCity(), request.getAddress());
        Theatre saved = theatreRepository.save(theatre);
        return convertToDTO(saved);
    }

    @Override
    public List<TheatreResponseDTO> getAllTheatres() {
        return theatreRepository.findAll().stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    @Override
    public TheatreResponseDTO getTheatreById(Long id) {
        Theatre theatre = theatreRepository.findById(id).orElseThrow(() -> new RuntimeException("Theatre not found"));
        return convertToDTO(theatre);
    }

    @Override
    public TheatreResponseDTO updateTheatre(Long id, TheatreRequestDTO request) {
        Theatre theatre = theatreRepository.findById(id).orElseThrow(() -> new RuntimeException("Theatre not found"));
        theatre.setName(request.getName());
        theatre.setCity(request.getCity());
        theatre.setAddress(request.getAddress());
        Theatre updated = theatreRepository.save(theatre);
        return convertToDTO(updated);
    }

    @Override
    public void deleteTheatre(Long id) {
        theatreRepository.deleteById(id);
    }

    private TheatreResponseDTO convertToDTO(Theatre theatre) {
        List<ScreenDTO> screenDTOS = theatre.getScreens().stream()
                .map(screen -> new ScreenDTO(screen.getId(), screen.getScreenName(), screen.getTotalSeats()))
                .collect(Collectors.toList());
        return new TheatreResponseDTO(theatre.getId(), theatre.getName(), theatre.getCity(), theatre.getAddress(),
                screenDTOS, theatre.getCreatedAt());
    }
}