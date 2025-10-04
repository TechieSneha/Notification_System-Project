package com.notification.system.NotificationSystem.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.notification.system.NotificationSystem.entities.NotificationAttempt;
import com.notification.system.NotificationSystem.repository.NotificationAttemptRepository;

@RestController
@RequestMapping("/api/notificationsAttempts")
public class NotificationAttemptController {
	 private final NotificationAttemptRepository attemptRepo;

	    public NotificationAttemptController(NotificationAttemptRepository attemptRepo) {
	        this.attemptRepo = attemptRepo;
	    }

	    @GetMapping("/{id}/attempts")
	    public List<NotificationAttempt> getAttempts(@PathVariable UUID id) {
	        return attemptRepo.findByNotificationId(id);
	    }
}
