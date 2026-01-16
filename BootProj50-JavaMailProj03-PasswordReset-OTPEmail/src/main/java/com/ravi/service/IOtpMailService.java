package com.ravi.service;

import com.ravi.model.OtpRequest;

public interface IOtpMailService {
	
	public void sendOtpMail(OtpRequest request)throws Exception;

}
