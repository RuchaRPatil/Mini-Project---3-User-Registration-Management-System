package com.user.app.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
@Component

public class Email_Service
{
	

	@Autowired		
	private JavaMailSender mailSender;
	
	//reading or fetching data from application.properties file
	@Value("${spring.mail.username}")
	private String from;
	
		
	public void sendMail(String to)
	{
		//Logic to send email
		SimpleMailMessage mail = new SimpleMailMessage();
		mail.setFrom(from);
		mail.setTo(to);
		mail.setSubject("Registration Done..");
		mail.setText("Your User Registration is Done...!! Thank you for registration .. You can sign-in now..");
	
		mailSender.send(mail);
		
		System.out.println("Mail send successfully");
	}

}
