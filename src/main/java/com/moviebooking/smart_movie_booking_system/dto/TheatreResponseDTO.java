package com.moviebooking.smart_movie_booking_system.dto;

import java.time.LocalDateTime;
import java.util.List;

public class TheatreResponseDTO {
    private Long id;
    private String name;
    private String city;
    private String address;
    private List<ScreenDTO> screens;
    private LocalDateTime createdAt;

    // constructors, getters, setters
    public TheatreResponseDTO() {}
    public TheatreResponseDTO(Long id, String name, String city, String address, List<ScreenDTO> screens, LocalDateTime createdAt) {
        this.id = id; this.name = name; this.city = city; this.address = address; this.screens = screens; this.createdAt = createdAt;
    }
    // getters & setters for all fields
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public List<ScreenDTO> getScreens() { return screens; }
    public void setScreens(List<ScreenDTO> screens) { this.screens = screens; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}