package com.notification.system.NotificationSystem.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.notification.system.NotificationSystem.entities.Notification;
import com.notification.system.NotificationSystem.entities.NotificationAttempt;
import com.notification.system.NotificationSystem.repository.NotificationAttemptRepository;
import com.notification.system.NotificationSystem.repository.NotificationRepository;
import com.notification.system.NotificationSystem.service.NotificationAttemptService;
import com.notification.system.NotificationSystem.service.NotificationService;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {
	private final NotificationService notificationService;
	private final NotificationAttemptService notificationAttemptService;
	private final NotificationRepository notificationRepo;

    public NotificationController(NotificationService notificationService, NotificationAttemptService notificationAttemptService, NotificationRepository notificationRepo) {
        this.notificationService = notificationService;
        this.notificationAttemptService = notificationAttemptService;
        this.notificationRepo = notificationRepo;
    }

    @GetMapping
    public List<Notification> allNotifications() {
        return notificationService.getAllNotifications();
    }

    @PostMapping("/addNotification")
    public Notification createNotification(@RequestBody Notification notification) {
        return notificationService.createNotification(notification);
        
    }

    @GetMapping("/{id}")
    public Notification getNotification(@PathVariable UUID id) {
        return notificationService.getNotification(id);
    }
    @PostMapping("/{id}/send")
    public ResponseEntity<String> sendNotification(@PathVariable UUID id) {
        Notification notification = notificationRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Notification not found"));

        notificationAttemptService.send(notification);
        return ResponseEntity.ok("Send attempts created");
    }
   
}
