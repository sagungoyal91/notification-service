package com.hrs.notification_service.event;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.hrs.notification_service.dto.NotificationRequest;
import com.hrs.notification_service.service.NotificationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.util.Map;

@Slf4j
@Component
@RequiredArgsConstructor
public class ReservationEventConsumer {

    private final NotificationService notificationService;

    @KafkaListener(
            topics = "reservation-created",
            groupId = "notification-group2"
    )
    public void handle(String message) {
        log.info("Received kafka message: {}", message);

        try {
            ObjectMapper mapper = new ObjectMapper();
            Map<String, Object> event =
                    mapper.readValue(message, Map.class);

            NotificationRequest req = new NotificationRequest();
            req.setType("EMAIL");
            req.setToUserId((String) event.get("customerId"));
            req.setReservationId((String) event.get("reservationId"));
            req.setMessage("Reservation confirmed");

            notificationService.send(req);

        } catch (Exception e) {
            log.error("Failed to parse message", e);
        }
    }
}

