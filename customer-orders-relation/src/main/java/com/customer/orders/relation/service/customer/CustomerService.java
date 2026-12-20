package com.customer.orders.relation.service.customer;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import com.customer.orders.relation.entity.customer.CustomerEntity;
import com.customer.orders.relation.entity.order.OrderEntity;
import com.customer.orders.relation.repository.customer.CustomerRepository;
import com.customer.orders.relation.request.customer.CustomerRequest;
import com.customer.orders.relation.request.order.OrderRequest;

@Service
public class CustomerService {
  
	
	@Autowired
	private CustomerRepository customerRepository;
	
	public String saveCustomer(CustomerRequest customerRequest) {
		
		CustomerEntity customerEntity = new CustomerEntity();
		
		///setting the customer details like category
		
		customerEntity.setCustomerName(customerRequest.getCustomerName());
		customerEntity.setEmail(customerRequest.getEmail());
		customerEntity.setMobileNumber(customerRequest.getMobileNumber());
		customerEntity.setAddress(customerRequest.getAddress());
		
		//now we can traverse through the products those are requested
	    List<OrderRequest> orders = customerRequest.getOrders();
	    
	    List<OrderEntity>  entityOrder = new ArrayList<OrderEntity>();
	    
	    
		for(OrderRequest orderReq : orders) {
			
			OrderEntity orderEntity = new OrderEntity();
			
			orderEntity.setOrderNumber(orderReq.getOrderNumber());
			orderEntity.setOrderStatus(orderReq.getOrderStatus());
			orderEntity.setPaymentStatus(orderReq.getPaymentStatus());
			orderEntity.setTotalAmount(orderReq.getTotalAmount());
			
	
			orderEntity.setCustomer(customerEntity);
			
			entityOrder.add(orderEntity);
			
			
		}
		
		customerEntity.setOrders(entityOrder);
		
		CustomerEntity response = customerRepository.save(customerEntity);
		
		String message = null;
		
		if (response.getCustomerId() > 0) {

			message = "customer created for " + response.getOrders().size() + " customer and order is "
					+ response.getCustomerId();

			System.out.println(message);
		}
		
       return message;   
		
	}
}
