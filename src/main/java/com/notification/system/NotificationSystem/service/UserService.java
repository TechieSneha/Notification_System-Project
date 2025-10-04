package com.notification.system.NotificationSystem.service;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.notification.system.NotificationSystem.entities.User;
import com.notification.system.NotificationSystem.repository.UserRepository;

@Service
public class UserService {
	private final UserRepository userRepo;

	public UserService(UserRepository userRepo) {
		this.userRepo = userRepo;
	}

	public User createUser(User user) {
		return userRepo.save(user);
	}

	public List<User> getAllUsers() {
		return userRepo.findAll();
	}

	public User getUser(UUID id) {
		return userRepo.findById(id).orElseThrow();
	}
}
