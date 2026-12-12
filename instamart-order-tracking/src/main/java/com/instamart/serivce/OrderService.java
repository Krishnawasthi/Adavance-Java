package com.instamart.serivce;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.instamart.dao.OrderDao;
import com.instamart.entity.Order;

@Service
public class OrderService {
	
	@Autowired
	OrderDao orderDao;
	
	public Order placeOrder(Order order) {
		
		return new Order();
		
	}
	

}
