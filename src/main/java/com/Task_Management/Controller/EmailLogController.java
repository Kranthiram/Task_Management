package com.Task_Management.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Task_Management.DTO.EmailLogDTO;
import com.Task_Management.Security.EmailService;

@RestController
@RequestMapping("/api/emails")
public class EmailLogController {

	@Autowired
	private EmailService emailService;
	
	@PostMapping("/send_password")
	public ResponseEntity<String> sendRestPassword(@RequestParam String to, @RequestParam String token){
		emailService.sendResetPasswordMail(to, token);
		return ResponseEntity.ok("Reset password email sent over on youremail");
	}
	
	@PostMapping("/notify")
	public ResponseEntity<String>notification(@RequestBody EmailLogDTO emailLog){
		emailService.notify(emailLog);
		return ResponseEntity.ok("Notification");
	}
}
