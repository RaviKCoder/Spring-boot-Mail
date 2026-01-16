package com.ravi.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Order {
	private String orderId;
	private String customerEmail;
	private String productName;
	private Integer quantity;
	private Double totalAmount;	
}
