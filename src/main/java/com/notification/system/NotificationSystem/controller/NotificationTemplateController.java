package com.notification.system.NotificationSystem.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.web.bind.annotation.*;


import com.notification.system.NotificationSystem.entities.NotificationTemplate;
import com.notification.system.NotificationSystem.service.NotificationTemplateService;

@RestController
@RequestMapping("/api/templates")
public class NotificationTemplateController {
	private final NotificationTemplateService templateService;

    public NotificationTemplateController(NotificationTemplateService templateService) {
        this.templateService = templateService;
    }
 
    @PostMapping
    public NotificationTemplate createTemplate(@RequestBody NotificationTemplate template) {
        return templateService.createTemplate(template);
    }

    @GetMapping
    public List<NotificationTemplate> getTemplates() {
        return templateService.getAllTemplates();
    }

    @GetMapping("/{id}")
    public NotificationTemplate getTemplateById(@PathVariable UUID id) {
        return templateService.getTemplateById(id);
    }
}
