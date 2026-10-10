package com.reservationapp.dto;

import com.reservationapp.entity.Notification;

import java.time.LocalDateTime;

public class NotificationDto {
    private Long id;
    private String message;
    private boolean readFlag;
    private LocalDateTime createdAt;

    public static NotificationDto from(Notification n) {
        NotificationDto d = new NotificationDto();
        d.id = n.getId();
        d.message = n.getMessage();
        d.readFlag = n.isReadFlag();
        d.createdAt = n.getCreatedAt();
        return d;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public boolean isReadFlag() { return readFlag; }
    public void setReadFlag(boolean readFlag) { this.readFlag = readFlag; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
