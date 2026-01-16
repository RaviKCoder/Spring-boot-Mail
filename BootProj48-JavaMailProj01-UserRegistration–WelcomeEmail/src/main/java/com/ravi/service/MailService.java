package com.ravi.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import com.ravi.model.MailRequest;
import com.ravi.model.User;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

@Service
public class MailService implements IMailService {

	@Autowired
	private JavaMailSender mailSender;
	
	@Override
	public void sendWelcomeMail(User user) throws MessagingException {
		
		String body="""
				
				Hello %s,

                Your account has been created successfully.
                Username: %s

                Thank you for registering with us!
				
				""".formatted(user.getName(),user.getUsername());
		
		MailRequest request=new MailRequest(user.getEmail(), "Welcome to Our Application", body);
		
		System.out.println("Preparing welcome email...");
		
		
		MimeMessage mimeMessage = mailSender.createMimeMessage();
		
		MimeMessageHelper mimeMessageHelper = new MimeMessageHelper(mimeMessage, true);
		
		mimeMessageHelper.setTo(request.getTo());
		mimeMessageHelper.setSubject(request.getSubject());
		mimeMessageHelper.setText(request.getBody());
		
		System.out.println("Sending email to: "+request.getTo());
		
		mailSender.send(mimeMessage);

		System.out.println("Welcome email sent successfully!");
		
	}

}
