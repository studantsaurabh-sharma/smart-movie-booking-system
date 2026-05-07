package com.moviebooking.smart_movie_booking_system;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling   // ✅ ye line add karo
public class SmartMovieBookingSystemApplication {
	public static void main(String[] args) {
		SpringApplication.run(SmartMovieBookingSystemApplication.class, args);
	}
}
	//entity
	//repository
	//service
	//service.impl
	//controller
	//dto
