package com.learning.advancejava.SpringBootProject.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Configures Spring Security for the application.
 * Current learning setup:
 * - POST /users is public.
 * - GET /users is public.
 * - Other endpoints require authentication.
 */
@Configuration
public class WebSecurity {

    /**
     * Provides BCrypt password encoding to UserServiceImpl.
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
    /**
     * Defines which endpoints are public and protected.
     */
    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http) throws Exception {
        http
                // Disable CSRF for this stateless REST API.
                .csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(auth -> auth

                        // Create user
                        .requestMatchers(
                                HttpMethod.POST,
                                "/users"
                        ).permitAll()

                        // Get all users
                        .requestMatchers(
                                HttpMethod.GET,
                                "/users"
                        ).permitAll()

                        // Get a single user
                        .requestMatchers(
                                HttpMethod.GET,
                                "/users/**"
                        ).permitAll()

                        // Update user
                        .requestMatchers(
                                HttpMethod.PUT,
                                "/users/**"
                        ).permitAll()

                        // Delete user
                        .requestMatchers(
                                HttpMethod.DELETE,
                                "/users/**"
                        ).permitAll()

                        .anyRequest().authenticated()
                )

                // Do not create server-side HTTP sessions.
                .sessionManagement(session ->
                        session.sessionCreationPolicy(
                                SessionCreationPolicy.STATELESS
                        )
                );
        return http.build();
    }
}