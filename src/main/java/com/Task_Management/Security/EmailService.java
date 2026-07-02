package com.Task_Management.Security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import com.Task_Management.DTO.EmailLogDTO;
import com.Task_Management.Entity.EmailLog;
import com.Task_Management.Repository.EmailLogRepository;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

@Service
public class EmailService {

	@Autowired
	private JavaMailSender mailSender;
	
	@Autowired
	private EmailLogRepository emailRepo;
	
	public void sendResetPasswordMail(String to, String token) {
		String resetLink="http://localhost:8383/auth/reset_password?token="+token;
		
		SimpleMailMessage message = new SimpleMailMessage();
		message.setTo(to);
		message.setSubject("Reset Your PAssword");
		message.setText("Click the link to reset your password:\n"+resetLink);
		
		mailSender.send(message);	
	}
	
	public String notify(EmailLogDTO email) {
		
		boolean sentStatus = false;
		
		try {
			MimeMessage message = mailSender.createMimeMessage();
			MimeMessageHelper helper = new MimeMessageHelper(message,true);
			
			helper.setTo(email.getRecepientEmail());
			helper.setSubject(email.getSubject());
			helper.setText(email.getBody(),true);
			
			mailSender.send(message);
		} catch(MessagingException e) {
			sentStatus = false;
		}
		
		EmailLog log = new EmailLog(email.getRecepientEmail(),email.getSubject(),email.getBody(),sentStatus);
		emailRepo.save(log);
		
		return sentStatus? "Email sent Successfully":"Email sending failed";
	}
}
