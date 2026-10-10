package com.reservationapp.dto;

import com.reservationapp.entity.Seat;
import com.reservationapp.entity.SeatClass;
import com.reservationapp.entity.SeatStatus;

public class SeatDto {
    private Long id;
    private String seatNumber;
    private SeatClass seatClass;
    private SeatStatus status;

    public static SeatDto from(Seat seat) {
        SeatDto d = new SeatDto();
        d.id = seat.getId();
        d.seatNumber = seat.getSeatNumber();
        d.seatClass = seat.getSeatClass();
        d.status = seat.getStatus();
        return d;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getSeatNumber() { return seatNumber; }
    public void setSeatNumber(String seatNumber) { this.seatNumber = seatNumber; }
    public SeatClass getSeatClass() { return seatClass; }
    public void setSeatClass(SeatClass seatClass) { this.seatClass = seatClass; }
    public SeatStatus getStatus() { return status; }
    public void setStatus(SeatStatus status) { this.status = status; }
}
