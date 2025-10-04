package com.notification.system.NotificationSystem.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.notification.system.NotificationSystem.entities.NotificationAttempt;

public interface NotificationAttemptRepository extends JpaRepository<NotificationAttempt, UUID> {
	List<NotificationAttempt> findByNotificationId(UUID notificationId);
}
