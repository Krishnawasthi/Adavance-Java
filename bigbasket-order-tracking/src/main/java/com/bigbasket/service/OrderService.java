package com.bigbasket.service;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bigbasket.entity.Order;
import com.bigbasket.reponse.OrderResponse;
import com.bigbasket.repository.OrderRepository;
import com.bigbasket.request.OrderRequest;

@Service
public class OrderService {

	

		@Autowired
		OrderRepository orderRepository;

		public OrderResponse doRideBooking(OrderRequest orderRequest) {
			System.out.println("BookingService.doRideBooking()::::::::::::::::::::::::::::::");

			Order order = new Order();
			  order.setCustomerName(orderRequest.getCustomerName());
		        order.setMobileNumber(orderRequest.getMobileNumber());
		        order.setProductName(orderRequest.getProductName());
		        order.setQuantity(orderRequest.getQuantity());
		        order.setDeliveryAddress(orderRequest.getDeliveryAddress());

		        // Set order date and status from backend
		        order.setOrderDate(LocalDate.now());
		        order.setOrderStatus("PLACED");


			
			//saving the order in database
			Order savedOrder = orderRepository.save(order);

			
				System.out.println(" order  done.. and booking id is : " + savedOrder.getOrderId());
			

			
			//preparing response
			OrderResponse response = new OrderResponse();

		  response.setOrderId(String.valueOf(savedOrder.getOrderId()));
	        response.setOrderStatus(savedOrder.getOrderStatus());
	        response.setCustomerName(savedOrder.getCustomerName());

			return response;
		}
	
}
