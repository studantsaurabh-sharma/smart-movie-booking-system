package com.moviebooking.smart_movie_booking_system.dto;

public class DashboardStatsDTO {
    private long totalUsers;
    private long totalBookings;
    private double totalRevenue;
    private String topMovie;

    public DashboardStatsDTO(long totalUsers, long totalBookings, double totalRevenue, String topMovie) {
        this.totalUsers = totalUsers;
        this.totalBookings = totalBookings;
        this.totalRevenue = totalRevenue;
        this.topMovie = topMovie;
    }

    public long getTotalUsers() { return totalUsers; }
    public void setTotalUsers(long totalUsers) { this.totalUsers = totalUsers; }
    public long getTotalBookings() { return totalBookings; }
    public void setTotalBookings(long totalBookings) { this.totalBookings = totalBookings; }
    public double getTotalRevenue() { return totalRevenue; }
    public void setTotalRevenue(double totalRevenue) { this.totalRevenue = totalRevenue; }
    public String getTopMovie() { return topMovie; }
    public void setTopMovie(String topMovie) { this.topMovie = topMovie; }
}