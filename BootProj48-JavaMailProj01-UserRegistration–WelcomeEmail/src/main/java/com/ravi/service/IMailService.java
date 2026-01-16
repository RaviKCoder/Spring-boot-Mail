package com.ravi.service;

import com.ravi.model.User;

public interface IMailService {
	
	public void sendWelcomeMail(User user) throws Exception;

}
