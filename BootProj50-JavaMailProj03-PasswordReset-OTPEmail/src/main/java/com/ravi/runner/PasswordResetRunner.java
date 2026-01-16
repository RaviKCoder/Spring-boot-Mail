package com.ravi.runner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.ravi.model.OtpGenerator;
import com.ravi.model.OtpRequest;
import com.ravi.service.IOtpMailService;

@Component
public class PasswordResetRunner implements CommandLineRunner {

	@Autowired
	IOtpMailService service;
	
	@Override
	public void run(String... args) throws Exception {
		
		System.out.println("Password reset requested...");
        System.out.println("Generating OTP...");
		
		OtpRequest request = OtpGenerator.generateOtp("rsravi433399@gmail.com");
		
		System.out.println("OTP generated: " + request.getOtp());

        service.sendOtpMail(request);
        
        System.out.println("OTP valid for 5 minutes.");
	}

}
