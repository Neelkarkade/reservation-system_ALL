package com.reservationapp.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.Map;

@RestController
@Tag(name = "Health")
public class HelloController {

    @Operation(summary = "Root check — no auth")
    @GetMapping("/")
    public Map<String, Object> home() {
        return Map.of(
                "message", "Reservation App Backend is running!",
                "health", "/api/health"
        );
    }

    @Operation(summary = "Simple public health check")
    @GetMapping("/api/health")
    public Map<String, Object> health() {
        return Map.of(
                "status", "UP",
                "service", "reservationapp",
                "time", Instant.now().toString()
        );
    }
}
