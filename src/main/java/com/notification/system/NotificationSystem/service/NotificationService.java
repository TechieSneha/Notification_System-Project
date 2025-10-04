package com.notification.system.NotificationSystem.service;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.notification.system.NotificationSystem.entities.Notification;
import com.notification.system.NotificationSystem.repository.NotificationRepository;

@Service
public class NotificationService {
	private final NotificationRepository notificationRepo;

	public NotificationService(NotificationRepository notificationRepo) {
		this.notificationRepo = notificationRepo;
	}

	public Notification createNotification(Notification notification) {
		return notificationRepo.save(notification);
	}

	public List<Notification> getAllNotifications() {
		return notificationRepo.findAll();
	}

	public Notification getNotification(UUID id) {
		return notificationRepo.findById(id).orElseThrow();
	}
	 //Scheduled task to send pending notifications
    @Scheduled(fixedRate = 30000) // every 30 seconds
    public void processPendingNotifications() {
        Instant now = Instant.now();
        List<Notification> pending = notificationRepo.findByStatusAndScheduledAtBefore("PENDING", now);

        for (Notification n : pending) {
            sendNotification(n);
        }

        // Retry logic
        List<Notification> retrying = notificationRepo.findByStatusAndNextAttemptAtBeforeAndAttemptsLessThan(
                "FAILED", now, 3);

        for (Notification n : retrying) {
            n.setStatus("PENDING"); // mark again as pending
            notificationRepo.save(n);
        }
    }

    private void sendNotification(Notification n) {
        System.out.println("Sending notification ID: " + n.getId());

        boolean success = Math.random() > 0.3;

        if (success) {
            n.setStatus("SENT");
        } else {
            n.setAttempts(n.getAttempts() + 1);
            n.setStatus("FAILED");
            n.setNextAttemptAt(Instant.now().plusSeconds(60)); // retry after 1 min
        }

        notificationRepo.save(n);
    }
}
