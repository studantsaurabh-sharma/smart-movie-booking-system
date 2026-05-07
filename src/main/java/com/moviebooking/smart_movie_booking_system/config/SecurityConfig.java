package com.moviebooking.smart_movie_booking_system.config;

import com.moviebooking.smart_movie_booking_system.security.JwtFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

    @Autowired
    private JwtFilter jwtFilter;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                // ✅ CORS Enable with Pattern Matching
                .cors(cors -> cors.configurationSource(corsConfigurationSource()))

                .csrf(csrf -> csrf.disable())

                .authorizeHttpRequests(auth -> auth
                        // 1. Auth APIs
                        .requestMatchers(
                                "/api/users/register",
                                "/api/auth/login"
                        ).permitAll()

                        // 2. Public APIs for Movies, Theatres etc.
                        .requestMatchers(
                                "/api/movies",
                                "/api/movies/**",
                                "/api/theatres",
                                "/api/theatres/**",
                                "/api/screens/theatre/*",
                                "/api/seats/screen/*",
                                "/api/shows",
                                "/api/shows/**"
                        ).permitAll()

                        // 3. Sabhi HTML files (Inhe top priority par rakha hai)
                        .requestMatchers(
                                "/",
                                "/index.html",
                                "/movies.html",
                                "/shows.html",
                                "/seat-selection.html",
                                "/booking-summary.html",
                                "/my-bookings.html",
                                "/admin.html",
                                "/admin-users.html",
                                "/admin-bookings.html",
                                "/admin-movies.html",
                                "/admin-shows.html",
                                "/ticket.html",
                                "/404.html",
                                "/error.html"
                        ).permitAll()

                        // 4. Static Resources
                        .requestMatchers(
                                "/style.css",
                                "/script.js",
                                "/favicon.ico",
                                "/assets/**",
                                "/css/**",
                                "/js/**"
                        ).permitAll()

                        // 5. Admin APIs - Inhe filter chain ke aakhiri rules mein rakha hai
                        .requestMatchers("/api/admin/**").hasAuthority("ROLE_ADMIN")

                        .anyRequest().authenticated()
                )

                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )

                // ✅ Important: JwtFilter ko static resources ke liye bypass karne ki koshish karein agar error aaye
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration config = new CorsConfiguration();

        // ✅ Fixed: setAllowedOriginPatterns use karein "*" ke saath taaki Port 8081 ka issue na aaye
        config.setAllowedOriginPatterns(List.of("*"));
        config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        config.setAllowedHeaders(List.of("*"));
        config.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        return source;
    }
}