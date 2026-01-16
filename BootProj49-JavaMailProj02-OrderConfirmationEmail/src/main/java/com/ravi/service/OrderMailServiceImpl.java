package com.ravi.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import com.ravi.model.Order;
import com.ravi.model.OrderMailDTO;
import jakarta.mail.internet.MimeMessage;
   
@Service
public class OrderMailServiceImpl implements IOrderMailService {
	
	@Autowired
	private JavaMailSender mailSender;

	@Override
	public void sendOrderConfirmation(Order order) throws Exception {
		
		System.out.println("Preparing order confirmation email...");
		
		String customerEmail = order.getCustomerEmail();
		String subject="Order Confirmation - "+order.getOrderId();
		String body="""
				
				Subject: %s
				
				Dear Customer,
				
				Your order has been placed successfully.

				Product: %s
				Quantity: %s
				Total Amount: ₹%s
				
				Thank you for shopping with us!

				""".formatted(subject,order.getProductName(),order.getQuantity(),order.getTotalAmount());
		
		System.out.println("Sending email to: "+customerEmail);
		
		OrderMailDTO orderMailDTO=new OrderMailDTO(customerEmail,subject, body);
		
		MimeMessage mimeMessage = mailSender.createMimeMessage();
		
		MimeMessageHelper mimeMessageHelper = new MimeMessageHelper(mimeMessage, true);
		
		mimeMessageHelper.setTo(orderMailDTO.getTo());
		mimeMessageHelper.setSubject(orderMailDTO.getSubject());
		mimeMessageHelper.setText(orderMailDTO.getMessage());
		
		mailSender.send(mimeMessage);
		
		System.out.println("Order confirmation email sent!");
	}
}
