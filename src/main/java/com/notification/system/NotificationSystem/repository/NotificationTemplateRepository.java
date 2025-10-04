package com.notification.system.NotificationSystem.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.notification.system.NotificationSystem.entities.NotificationTemplate;

public interface NotificationTemplateRepository extends JpaRepository<NotificationTemplate, UUID>{

}
