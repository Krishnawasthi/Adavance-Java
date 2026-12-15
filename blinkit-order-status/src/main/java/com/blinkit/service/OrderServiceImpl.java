package com.blinkit.service;

import org.springframework.stereotype.Service;

import com.blinkit.model.Order;
import com.blinkit.repository.OrderRepository;

@Service
public class OrderServiceImpl implements OrderService  {

	private final OrderRepository orderRepository;
	
	public OrderServiceImpl(OrderRepository orderRepository) {
		super();
		this.orderRepository = orderRepository;
	}
	
	
	@Override
	public Order placeOrder(Order order) {
		
		
		if(order == null) {
			
			throw new IllegalArgumentException("Order cannot be null");
		}
		if (order.getOrderItems() == null || order.getOrderItems().isEmpty()) {
			
			
			throw new IllegalArgumentException("At least there should be one item to be placed");
		}
		
		return null;
	}


	@Override
	public Order getOrderById(String orderId) {
		
		return null;
	}
	

}
