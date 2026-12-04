package com.zepto.orderservice;

import org.springframework.stereotype.Service;

import com.zepto.response.OrderResponse;

@Service
public class OrderService {
	
	public OrderResponse getOrderStatus(String orderID) {
		

		OrderResponse orderRespone = new  OrderResponse();
		
		 orderRespone.setMessage("Your item has delivered on time");
		 orderRespone.setOrderID(orderID);
		 orderRespone.setOrderName("Iphone 17 pro max");
		 orderRespone.setOrderNumber(orderID);
		 orderRespone.setOrderStatus("Delivered");
		 orderRespone.setPaymentStatus("Paid");
		
		
		
		return orderRespone;
		
		
		
		
		
	}

}
