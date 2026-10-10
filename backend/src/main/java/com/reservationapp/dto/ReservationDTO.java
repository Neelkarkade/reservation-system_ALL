package com.reservationapp.dto;

import com.reservationapp.entity.Reservation;
import com.reservationapp.entity.ReservationStatus;
import com.reservationapp.entity.TransportMode;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class ReservationDto {
    private Long id;
    private Long tripId;
    private Long seatId;
    private String passengerName;
    private ReservationStatus status;
    private String pnr;
    private LocalDate travelDate;
    private TransportMode mode;
    private String operatorName;
    private String tripCode;
    private String source;
    private String destination;
    private LocalDateTime departureAt;
    private String seatNumber;
    private BigDecimal fare;

    public static ReservationDto from(Reservation r) {
        ReservationDto d = new ReservationDto();
        d.id = r.getId();
        d.tripId = r.getTrip().getId();
        d.seatId = r.getSeat().getId();
        d.passengerName = r.getPassengerName();
        d.status = r.getStatus();
        d.pnr = r.getPnr();
        d.travelDate = r.getTravelDate();
        d.mode = r.getTrip().getMode();
        d.operatorName = r.getTrip().getOperatorName();
        d.tripCode = r.getTrip().getTripCode();
        d.source = r.getTrip().getSource();
        d.destination = r.getTrip().getDestination();
        d.departureAt = r.getTrip().getDepartureAt();
        d.seatNumber = r.getSeat().getSeatNumber();
        d.fare = r.getTrip().getFare();
        return d;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getTripId() { return tripId; }
    public void setTripId(Long tripId) { this.tripId = tripId; }
    public Long getSeatId() { return seatId; }
    public void setSeatId(Long seatId) { this.seatId = seatId; }
    public String getPassengerName() { return passengerName; }
    public void setPassengerName(String passengerName) { this.passengerName = passengerName; }
    public ReservationStatus getStatus() { return status; }
    public void setStatus(ReservationStatus status) { this.status = status; }
    public String getPnr() { return pnr; }
    public void setPnr(String pnr) { this.pnr = pnr; }
    public LocalDate getTravelDate() { return travelDate; }
    public void setTravelDate(LocalDate travelDate) { this.travelDate = travelDate; }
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
    public String getSeatNumber() { return seatNumber; }
    public void setSeatNumber(String seatNumber) { this.seatNumber = seatNumber; }
    public BigDecimal getFare() { return fare; }
    public void setFare(BigDecimal fare) { this.fare = fare; }
}
