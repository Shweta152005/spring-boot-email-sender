package com.email.EmailVerification.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class EmailController {
	@Autowired
	private JavaMailSender mailSender;
	@GetMapping("/send")
	public String sendMail() {
		SimpleMailMessage message=new SimpleMailMessage();
		message.setTo("patilshweta5321@gmail.com");
		message.setSubject("Welcome");
		message.setText("JSpiders Rajajinagar");
		
		mailSender.send(message);
		return "Email sent successfully";
	}

}
