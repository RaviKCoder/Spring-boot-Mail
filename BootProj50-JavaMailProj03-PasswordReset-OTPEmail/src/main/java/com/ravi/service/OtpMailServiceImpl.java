package com.ravi.service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import com.ravi.model.OtpRequest;

import jakarta.mail.internet.MimeMessage;

@Service
public class OtpMailServiceImpl implements IOtpMailService {

	@Autowired
	private JavaMailSender mailSender;
	
	@Override
	public void sendOtpMail(OtpRequest request) throws Exception {
	
		 // OTP validation (expiry check)
        if (request.getExpiryTime().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("OTP expired");
        }
		
	
		String mailBody =
				"Subject: Password Reset OTP\r\n"+
                "Dear User,\n\n" +
                "Your OTP for password reset is: " + request.getOtp() + "\n" +
                "This OTP is valid for 5 minutes.\n\n" +
                "Do not share this OTP with anyone.";
		
		
		MimeMessage mimeMessage = mailSender.createMimeMessage();
		
		MimeMessageHelper mimeMessageHelper = new MimeMessageHelper(mimeMessage,true);
		
		mimeMessageHelper.setTo(request.getEmail());
		mimeMessageHelper.setSubject("Password Reset OTP");
		mimeMessageHelper.setText(mailBody);
		
		System.out.println("Sending OTP to: " + request.getEmail());
		
		mailSender.send(mimeMessage);
		
		System.out.println("OTP email sent successfully!");
	}
}
