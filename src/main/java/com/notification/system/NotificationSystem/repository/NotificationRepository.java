package com.notification.system.NotificationSystem.repository;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.notification.system.NotificationSystem.entities.Notification;

public interface NotificationRepository extends JpaRepository<Notification, UUID>{
	List<Notification> findByStatusAndScheduledAtBefore(String status, Instant now);
	List<Notification> findByStatusAndNextAttemptAtBeforeAndAttemptsLessThan(String status, Instant now, int maxAttempts);
}
