package com.blinkit.service;

import org.springframework.stereotype.Service;

import com.blinkit.model.Order;

public interface OrderService {
	
	Order placeOrder(Order order);
	Order getOrderById(String orderId);

}
