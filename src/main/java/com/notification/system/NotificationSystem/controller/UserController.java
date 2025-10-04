package com.notification.system.NotificationSystem.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.web.bind.annotation.*;

import com.notification.system.NotificationSystem.entities.User;
import com.notification.system.NotificationSystem.service.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController {
   private  final UserService userService;
   
   public UserController(UserService userService) {
	   this.userService = userService;
   }
   @GetMapping
   public List<User> allUser() {
	   return userService.getAllUsers();
   }
   @PostMapping
   public User createUser(@RequestBody User user) {
	   System.out.println(user);
       return userService.createUser(user);
   }

   @GetMapping("/{id}")
   public User getUser(@PathVariable UUID id) {
       return userService.getUser(id);
   }
}
