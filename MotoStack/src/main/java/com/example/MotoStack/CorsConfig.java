package com.example.MotoStack;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig {

    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/api/**") // Permite CORS pentru toate rutele care incep cu /api
                        .allowedOrigins("http://localhost:3000", "http://localhost:5173") // Porturile uzuale de React/Vite
                        .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS") // Metodele permise
                        .allowedHeaders("*") // Permite toate headerele
                        .allowCredentials(true); // Permite trimiterea de cookies sau headere de autentificare
            }
        };
    }
}
