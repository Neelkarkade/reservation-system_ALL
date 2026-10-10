package com.reservationapp.controller;

import com.reservationapp.dto.ReservationDto;
import com.reservationapp.dto.TripDto;
import com.reservationapp.dto.TripRequest;
import com.reservationapp.service.ReservationService;
import com.reservationapp.service.TripService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@Tag(name = "Admin")
public class AdminController {

    private final TripService tripService;
    private final ReservationService reservationService;

    public AdminController(TripService tripService, ReservationService reservationService) {
        this.tripService = tripService;
        this.reservationService = reservationService;
    }

    @Operation(summary = "List all trips")
    @GetMapping("/trips")
    public List<TripDto> list() {
        return tripService.listAll();
    }

    @Operation(summary = "Create a trip and generate seats")
    @PostMapping("/trips")
    public TripDto create(@Valid @RequestBody TripRequest request) {
        return tripService.create(request);
    }

    @Operation(summary = "Update a trip")
    @PutMapping("/trips/{id}")
    public TripDto update(@PathVariable Long id, @Valid @RequestBody TripRequest request) {
        return tripService.update(id, request);
    }

    @Operation(summary = "Cancel a trip")
    @DeleteMapping("/trips/{id}")
    public void delete(@PathVariable Long id) {
        tripService.delete(id);
    }

    @Operation(summary = "All reservations")
    @GetMapping("/reservations")
    public List<ReservationDto> reservations() {
        return reservationService.all();
    }
}
