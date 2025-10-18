package com.example.webh2.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
                .csrf(csrf -> csrf.disable()) // Disable CSRF for REST APIs, if applicable
                .headers(headers -> headers.frameOptions(frameOptionsConfig -> frameOptionsConfig.disable()))// For incomplete ui, we need this line to disable frameOptionConfig.
                .authorizeHttpRequests(authorize -> authorize
                        .requestMatchers("/h2-console/**").permitAll() // Allow access to /api/h2-console/** without authentication
                        .requestMatchers("/api/books/**").permitAll() // Allow access to /api/books/** without authentication
                        .requestMatchers("/api/admin/**").hasRole("ADMIN") // Require ADMIN role for /api/admin/**
                        .anyRequest().authenticated() // All other requests require authentication

                )
                .build();
    }
}
