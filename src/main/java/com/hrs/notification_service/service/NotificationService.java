package com.hrs.notification_service.service;

import com.hrs.notification_service.dto.NotificationRequest;
import com.hrs.notification_service.entity.Notification;
import com.hrs.notification_service.repo.NotificationRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Slf4j
@Service
public class NotificationService {

    @Autowired
    private NotificationRepository repo;

    public Notification send(NotificationRequest req) {
        log.info("inside Notification service:send() {}", req);
        boolean sent = simulateSend();

        Notification n = Notification.builder()
                .type(req.getType())
                .toUserId(req.getToUserId())
                .reservationId(req.getReservationId())
                .message(req.getMessage())
                .status(sent ? "SENT" : "FAILED")
                .createdAt(Instant.now())
                .build();
        log.info("data saved in notification db");
        return repo.save(n);

    }

    private boolean simulateSend() {
        return true;
    }

    public List<Notification> findByReservationId(String id) {
        return repo.findByReservationId(id);
    }
}
