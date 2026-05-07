package com.moviebooking.smart_movie_booking_system.service.impl;

import com.moviebooking.smart_movie_booking_system.dto.ScreenRequestDTO;
import com.moviebooking.smart_movie_booking_system.dto.ScreenResponseDTO;
import com.moviebooking.smart_movie_booking_system.entity.Screen;
import com.moviebooking.smart_movie_booking_system.entity.Theatre;
import com.moviebooking.smart_movie_booking_system.repository.ScreenRepository;
import com.moviebooking.smart_movie_booking_system.repository.TheatreRepository;
import com.moviebooking.smart_movie_booking_system.service.ScreenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ScreenServiceImpl implements ScreenService {

    @Autowired
    private ScreenRepository screenRepository;

    @Autowired
    private TheatreRepository theatreRepository;

    @Override
    public ScreenResponseDTO addScreen(ScreenRequestDTO request) {
        // Find theatre by id
        Theatre theatre = theatreRepository.findById(request.getTheatreId())
                .orElseThrow(() -> new RuntimeException("Theatre not found with id: " + request.getTheatreId()));

        // Create new screen
        Screen screen = new Screen(request.getScreenName(), request.getTotalSeats(), theatre);
        Screen saved = screenRepository.save(screen);

        // Return DTO
        return new ScreenResponseDTO(saved.getId(), saved.getScreenName(), saved.getTotalSeats(), saved.getTheatre().getId());
    }

    @Override
    public List<ScreenResponseDTO> getScreensByTheatre(Long theatreId) {
        List<Screen> screens = screenRepository.findByTheatreId(theatreId);
        return screens.stream()
                .map(screen -> new ScreenResponseDTO(screen.getId(), screen.getScreenName(), screen.getTotalSeats(), screen.getTheatre().getId()))
                .collect(Collectors.toList());
    }
}