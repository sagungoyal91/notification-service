package com.hrs.notification_service.dto;

import lombok.Data;

@Data
public class NotificationRequest {

    private String type;
    private String toUserId;
    private String reservationId;
    private String message;
}

