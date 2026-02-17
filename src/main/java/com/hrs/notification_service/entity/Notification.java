package com.hrs.notification_service.entity;

import lombok.Builder;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Document(collection = "notifications")
@Data
@Builder
public class Notification {

    @Id
    private String id;

    private String type; // EMAIL / SMS

    private String toUserId;

    private String reservationId;

    private String message;

    private String status; // SENT / FAILED

    private Instant createdAt;
}

