package com.notification.system.NotificationSystem.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.notification.system.NotificationSystem.entities.User;

public interface UserRepository extends JpaRepository<User, UUID>{

}
