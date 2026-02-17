package com.hrs.notification_service.controller;

import com.hrs.notification_service.dto.NotificationRequest;
import com.hrs.notification_service.entity.Notification;
import com.hrs.notification_service.service.NotificationService;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/v1/notification")
public class NotificationController {

    @Autowired
    private NotificationService service;

    @PostMapping("/send")
    public ResponseEntity<Notification> send(
            @RequestBody NotificationRequest req) {
log.info("send method of notification service");
        return ResponseEntity.ok(service.send(req));
    }

    @GetMapping("/reservation/{id}")
    public ResponseEntity<List<Notification>> getByReservation(
            @PathVariable String id) {

        return ResponseEntity.ok(service.findByReservationId(id));
    }
}
