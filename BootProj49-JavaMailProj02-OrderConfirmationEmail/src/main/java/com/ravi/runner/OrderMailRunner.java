package com.ravi.runner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.ravi.model.Order;
import com.ravi.service.IOrderMailService;
@Component
public class OrderMailRunner implements CommandLineRunner {

	@Autowired
	IOrderMailService service;
	
	@Override
	public void run(String... args) throws Exception {
		
		
		Order order=new Order("ORD1023", "rsravi433399@gmail.com", "Laptop", 1, 50000.0);
		
		System.out.println("Order placed successfully!");
		System.out.println("Order ID: "+order.getOrderId());
		
		service.sendOrderConfirmation(order);
		

	}

}
