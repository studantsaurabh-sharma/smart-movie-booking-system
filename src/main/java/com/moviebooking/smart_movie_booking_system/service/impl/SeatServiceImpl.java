package com.moviebooking.smart_movie_booking_system.service.impl;

import com.moviebooking.smart_movie_booking_system.entity.Screen;
import com.moviebooking.smart_movie_booking_system.entity.Seat;
import com.moviebooking.smart_movie_booking_system.repository.ScreenRepository;
import com.moviebooking.smart_movie_booking_system.repository.SeatRepository;
import com.moviebooking.smart_movie_booking_system.service.SeatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class SeatServiceImpl implements SeatService {

    @Autowired
    private SeatRepository seatRepository;

    @Autowired
    private ScreenRepository screenRepository;

    @Override
    public void generateSeatsForScreen(Long screenId, int totalSeats) {
        Screen screen = screenRepository.findById(screenId)
                .orElseThrow(() -> new RuntimeException("Screen not found"));

        List<Seat> seats = new ArrayList<>();
        int rows = (int) Math.ceil(totalSeats / 10.0);
        int seatCounter = 1;

        for (int i = 0; i < rows; i++) {
            char rowChar = (char) ('A' + i);
            for (int j = 1; j <= 10 && seatCounter <= totalSeats; j++) {
                String seatNumber = rowChar + String.valueOf(j);
                Seat seat = new Seat(seatNumber, screen);
                seats.add(seat);
                seatCounter++;
            }
        }
        seatRepository.saveAll(seats);
    }

    @Override
    public List<Seat> getSeatsByScreen(Long screenId) {
        return seatRepository.findByScreenId(screenId);
    }
}