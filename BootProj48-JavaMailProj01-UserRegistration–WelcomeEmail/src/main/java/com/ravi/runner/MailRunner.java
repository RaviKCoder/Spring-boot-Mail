package com.ravi.runner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.ravi.model.User;
import com.ravi.service.IMailService;

@Component
public class MailRunner implements CommandLineRunner {

	@Autowired
	IMailService service;
	
	@Override
	public void run(String... args) throws Exception {
		
		System.out.println("Application started...");
		
		User user=new User(1001, "Amit kumar", "amitkumarkasera087@gmail.com","Amit");
		
		System.out.println("Registering new user: "+user.getName());
		
		service.sendWelcomeMail(user);

	}

}
