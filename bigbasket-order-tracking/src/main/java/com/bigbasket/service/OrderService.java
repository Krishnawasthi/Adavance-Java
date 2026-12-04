package com.bigbasket.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bigbasket.entity.Order;
import com.bigbasket.reponse.OrderResponse;
import com.bigbasket.repository.OrderRepository;
import com.bigbasket.request.OrderRequest;

@Service
public class OrderService {

	@Service
	public class BookingService {

		@Autowired
		OrderRepository orderRepository;

		public OrderResponse doRideBooking(OrderRequest orderRequest) {
			System.out.println("BookingService.doRideBooking()::::::::::::::::::::::::::::::");

			Order order = new Order();

			order.setCustomerName(orderRequest.getCustomerName());
			order.setDeliveryAddress(orderRequest.getDeliveryAddress());
			order.setMobileNumber(orderRequest.getMobileNumber());
			order.setOrderDate(orderRequest.getOrderDate());
			order.setProductName(orderRequest.getProductName());
			order.setQuantity(orderRequest.getQuantity());
			order.setOrderStatus(orderRequest.getOrderStatus());

			Order orderResponse = orderRepository.save(order);

			if (orderResponse.getOrderId() > 0) {
				System.out.println(" order  done.. and booking id is : " + orderResponse.getOrderId());
			}

			OrderResponse response = new OrderResponse();

			response.setOrderId(orderResponse.getOrderId() +"");
			response.setOrderStatus("CONFIRMED");
			response.setCustomerName(bookingEntityResponse.getCustomerName());

			return response;
		}
	
}
