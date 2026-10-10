package com.reservationapp.controller;

import com.reservationapp.dto.NotificationDto;
import com.reservationapp.security.CurrentUserService;
import com.reservationapp.service.NotificationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notifications")
@Tag(name = "Notifications")
public class NotificationController {

    private final NotificationService notificationService;
    private final CurrentUserService currentUserService;

    public NotificationController(NotificationService notificationService, CurrentUserService currentUserService) {
        this.notificationService = notificationService;
        this.currentUserService = currentUserService;
    }

    @Operation(summary = "My notifications")
    @GetMapping("/me")
    public List<NotificationDto> mine() {
        Long userId = currentUserService.requireUser().getId();
        return notificationService.mine(userId).stream().map(NotificationDto::from).toList();
    }

    @Operation(summary = "Mark notification as read")
    @PostMapping("/{id}/read")
    public void markRead(@PathVariable Long id) {
        notificationService.markRead(currentUserService.requireUser().getId(), id);
    }
}
