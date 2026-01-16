package com.ravi.model;

import java.time.LocalDateTime;
import java.util.Random;

public class OtpGenerator {
	
	public static OtpRequest generateOtp(String email){
		
		Random random=new Random();
		
		Long otpValue=random.nextLong(900000);
		
		OtpRequest request=new OtpRequest(email, otpValue, LocalDateTime.now().plusMinutes(5));
		return request;
		
	}
}

