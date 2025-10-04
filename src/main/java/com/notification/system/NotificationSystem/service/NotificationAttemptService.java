package com.notification.system.NotificationSystem.service;

import java.time.Instant;

import org.springframework.stereotype.Service;

import com.notification.system.NotificationSystem.entities.Notification;
import com.notification.system.NotificationSystem.entities.NotificationAttempt;
import com.notification.system.NotificationSystem.repository.NotificationAttemptRepository;

@Service
public class NotificationAttemptService {
	private final NotificationAttemptRepository attemptRepo;

    public NotificationAttemptService(NotificationAttemptRepository attemptRepo) {
        this.attemptRepo = attemptRepo;
    }

    public void send(Notification notification) {
        int attempt = 1;
        boolean success = false;

        while (!success && attempt <= 5) {
            try {
                // Simulate send (50% chance of failure)
                if (Math.random() < 0.5) {
                    throw new RuntimeException("Simulated network failure");
                }

                logAttempt(notification, attempt, "SUCCESS", null, "Provider 200 OK");
                success = true;

            } catch (Exception ex) {
                logAttempt(notification, attempt, "FAILED", ex.getMessage(), null);

                try {
                    long delay = (long) Math.pow(2, attempt) * 1000L; // exponential backoff
                    Thread.sleep(delay);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                }

                attempt++;
            }
        }
    }

    private void logAttempt(Notification notification, int attemptNum, String status, String errorMsg, String providerResponse) {
        NotificationAttempt attempt = new NotificationAttempt();
        attempt.setNotification(notification);
        attempt.setAttemptNum(attemptNum);
        attempt.setStatus(status);
        attempt.setErrorMessage(errorMsg);
        attempt.setProviderResponse(providerResponse);
        attempt.setCreatedAt(Instant.now());
        attemptRepo.save(attempt);
    }
}
