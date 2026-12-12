package com.instamart.serivce;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.instamart.dao.OrderDao;
import com.instamart.entity.Order;

import jakarta.transaction.Transactional;

@Service

public class OrderService {

	private static final String STATUS_PLACED = "PLACED";
	private static final String ID_PREFIX = "ORD";
	private static final int FIRST_ID_NUMBER = 1001;

	@Autowired
	private OrderDao orderDao;

	// place order
	@Transactional
	public Order placeOrder(Order order) {

		// validate order
		validateOrder(order);

		order.setOrderId(generateOrderId());
		order.setOrderDate(LocalDate.now());
		order.setOrderStatus(STATUS_PLACED);

		orderDao.save(order);

		return order;

	}

	// get order status
	@Transactional
	public Order getOrderById(String order_Id) {

		if (order_Id == null || order_Id.trim().isEmpty()) {

			return null;
		}
       
		return orderDao.findById(order_Id.trim().toUpperCase()).orElse(null);

	}

	// validate orders

	private void validateOrder(Order order) {

		if (order == null) {

			throw new IllegalArgumentException("Order datails are nrequired");

		}

		if (isBlank(order.getCustomerName())) {

			throw new IllegalArgumentException("Customer name is required");

		}
		if (isBlank(order.getMobileNumber())) {

			throw new IllegalArgumentException("Mobile number is required");

		}
		if (!order.getMobileNumber().trim().matches("\\d{10}")){

			throw new IllegalArgumentException("Mobile number must contain exactly 10 digits");

		}
		if(isBlank(order.getProductName())) {
			
			throw new IllegalArgumentException("Product name is required");
		}
		
		if(order.getQuantity() <= 0) {
			
			throw new IllegalArgumentException("Product quantity must be greater than zero");
			
		}
		
		if(isBlank(order.getDeliveryAddress())) {
			
			throw new IllegalArgumentException("Delivery address is required"); 
			
		}
		  
		
		//store clean values
		
		order.setCustomerName(order.getCustomerName().trim());
		order.setMobileNumber(order.getMobileNumber().trim());
		order.setProductName(order.getProductName().trim());
		order.setDeliveryAddress(order.getDeliveryAddress().trim());
		

	}

	// this method is responsible for null entries for validaion
	private boolean isBlank(String value) {

		return value == null || value.trim().isEmpty();
	}
	
	
	//----------------------GENERATE ORDER ID----------------------------------//
	
	private String generateOrderId() {
		
		String lastId = orderDao.findLastOrderId();
		if(lastId == null) {
			
			return ID_PREFIX + FIRST_ID_NUMBER;
		}
		
		
		int lastNumber = Integer.parseInt(lastId.substring(ID_PREFIX.length()));
		
		return ID_PREFIX + (lastNumber+ 1);
		
	}
	
	

}