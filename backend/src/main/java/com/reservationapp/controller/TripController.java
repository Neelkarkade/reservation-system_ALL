package com.reservationapp.controller;

import com.reservationapp.dto.TripDto;
import com.reservationapp.entity.TransportMode;
import com.reservationapp.service.TripService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/trips")
@Tag(name = "Trips")
public class TripController {

    private final TripService tripService;

    public TripController(TripService tripService) {
        this.tripService = tripService;
    }

    @Operation(summary = "Search bus, train, or flight trips")
    @GetMapping("/search")
    public List<TripDto> search(
            @RequestParam(required = false) TransportMode mode,
            @RequestParam(required = false) String source,
            @RequestParam(required = false) String destination,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date
    ) {
        return tripService.search(mode, source, destination, date);
    }

    @Operation(summary = "Trip details and seat map")
    @GetMapping("/{id}")
    public TripDto get(@PathVariable Long id) {
        return tripService.getWithSeats(id);
    }
}
