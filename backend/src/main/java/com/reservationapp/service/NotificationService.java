package com.reservationapp.service;

import com.reservationapp.entity.Notification;
import com.reservationapp.entity.User;
import com.reservationapp.repository.NotificationRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotificationService {

    private static final Logger log = LoggerFactory.getLogger(NotificationService.class);

    private final NotificationRepository notificationRepository;

    public NotificationService(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    public void notify(User user, String message) {
        Notification n = new Notification();
        n.setUser(user);
        n.setMessage(message);
        n.setReadFlag(false);
        notificationRepository.save(n);
        log.debug("Notification for {}: {}", user.getEmail(), message);
    }

    public List<Notification> mine(Long userId) {
        return notificationRepository.findByUserIdOrderByCreatedAtDesc(userId);
    }

    public void markRead(Long userId, Long id) {
        Notification n = notificationRepository.findByIdAndUserId(id, userId)
                .orElseThrow(() -> new com.reservationapp.exception.ApiException(404, "Notification not found"));
        n.setReadFlag(true);
        notificationRepository.save(n);
    }
}
