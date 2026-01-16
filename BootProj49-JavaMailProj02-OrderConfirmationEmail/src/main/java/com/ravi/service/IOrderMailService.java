package com.ravi.service;

import com.ravi.model.Order;

public interface IOrderMailService {

	public void sendOrderConfirmation(Order order) throws Exception;

}
