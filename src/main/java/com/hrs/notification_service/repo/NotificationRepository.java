package com.hrs.notification_service.repo;

import com.hrs.notification_service.entity.Notification;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface NotificationRepository extends MongoRepository<Notification, String> {

    List<Notification> findByReservationId(String reservationId);
}

