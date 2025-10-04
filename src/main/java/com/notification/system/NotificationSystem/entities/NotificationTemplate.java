package com.notification.system.NotificationSystem.entities;

import java.time.Instant;
import java.util.UUID;

import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(name = "notification_templates")
@NoArgsConstructor
@AllArgsConstructor
public class NotificationTemplate {
	@Id
    @GeneratedValue
    private UUID id;

    private String name;     // e.g., WelcomeEmail
    private String channel;  // EMAIL | SMS | PUSH

    private String subject;

    @Column(columnDefinition = "TEXT")
    private String body;

    private Instant createdAt = Instant.now();

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getChannel() {
		return channel;
	}

	public void setChannel(String channel) {
		this.channel = channel;
	}

	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}

	public String getBody() {
		return body;
	}

	public void setBody(String body) {
		this.body = body;
	}

	public Instant getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(Instant createdAt) {
		this.createdAt = createdAt;
	}
    
}
