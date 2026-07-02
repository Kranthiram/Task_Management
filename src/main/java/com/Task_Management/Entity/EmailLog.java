package com.Task_Management.Entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="email_logs")

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmailLog {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String recepientEmail;
	private String subject;
	@Column(length=5000)
	private String body;
	
	private boolean sendStatus;
	private LocalDateTime createdAt = LocalDateTime.now();
	public String getRecepientEmail() {
		return recepientEmail;
	}
	
	public EmailLog(String recepientEmail, String subject, String body, boolean sentStatus) {
		this.recepientEmail=recepientEmail;
		this.subject=subject;
		this.body=body;
		this.sendStatus=sentStatus;
	}
	
	public void setRecepientEmail(String recepientEmail) {
		this.recepientEmail = recepientEmail;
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
	public boolean isSendStatus() {
		return sendStatus;
	}
	public void setSendStatus(boolean sendStatus) {
		this.sendStatus = sendStatus;
	}
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
	
	
}
