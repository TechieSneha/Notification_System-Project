package com.notification.system.NotificationSystem.service;

import org.springframework.stereotype.Service;

import com.notification.system.NotificationSystem.entities.NotificationTemplate;
import com.notification.system.NotificationSystem.repository.NotificationTemplateRepository;

import java.util.List;
import java.util.UUID;

@Service
public class NotificationTemplateService {
	private final NotificationTemplateRepository repository;

    public NotificationTemplateService(NotificationTemplateRepository repository) {
        this.repository = repository;
    }

    public NotificationTemplate createTemplate(NotificationTemplate template) {
        return repository.save(template);
    }

    public List<NotificationTemplate> getAllTemplates() {
        return repository.findAll();
    }

    public NotificationTemplate getTemplateById(UUID id) {
        return repository.findById(id).orElse(null);
    }
}
