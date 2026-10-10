package com.reservationapp.dto;

import com.reservationapp.entity.TransportMode;
import com.reservationapp.entity.Trip;
import com.reservationapp.entity.TripStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class TripDto {
    private Long id;
    private TransportMode mode;
    private String operatorName;
    private String tripCode;
    private String source;
    private String destination;
    private LocalDateTime departureAt;
    private LocalDateTime arrivalAt;
    private BigDecimal fare;
    private int seatCapacity;
    private long availableSeats;
    private TripStatus status;
    private List<SeatDto> seats;

    public static TripDto from(Trip trip, long availableSeats) {
        TripDto d = new TripDto();
        d.id = trip.getId();
        d.mode = trip.getMode();
        d.operatorName = trip.getOperatorName();
        d.tripCode = trip.getTripCode();
        d.source = trip.getSource();
        d.destination = trip.getDestination();
        d.departureAt = trip.getDepartureAt();
        d.arrivalAt = trip.getArrivalAt();
        d.fare = trip.getFare();
        d.seatCapacity = trip.getSeatCapacity();
        d.availableSeats = availableSeats;
        d.status = trip.getStatus();
        return d;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public TransportMode getMode() { return mode; }
    public void setMode(TransportMode mode) { this.mode = mode; }
    public String getOperatorName() { return operatorName; }
    public void setOperatorName(String operatorName) { this.operatorName = operatorName; }
    public String getTripCode() { return tripCode; }
    public void setTripCode(String tripCode) { this.tripCode = tripCode; }
    public String getSource() { return source; }
    public void setSource(String source) { this.source = source; }
    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }
    public LocalDateTime getDepartureAt() { return departureAt; }
    public void setDepartureAt(LocalDateTime departureAt) { this.departureAt = departureAt; }
    public LocalDateTime getArrivalAt() { return arrivalAt; }
    public void setArrivalAt(LocalDateTime arrivalAt) { this.arrivalAt = arrivalAt; }
    public BigDecimal getFare() { return fare; }
    public void setFare(BigDecimal fare) { this.fare = fare; }
    public int getSeatCapacity() { return seatCapacity; }
    public void setSeatCapacity(int seatCapacity) { this.seatCapacity = seatCapacity; }
    public long getAvailableSeats() { return availableSeats; }
    public void setAvailableSeats(long availableSeats) { this.availableSeats = availableSeats; }
    public TripStatus getStatus() { return status; }
    public void setStatus(TripStatus status) { this.status = status; }
    public List<SeatDto> getSeats() { return seats; }
    public void setSeats(List<SeatDto> seats) { this.seats = seats; }
}
