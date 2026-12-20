package com.customer.orders.relation.request.customer;

import java.util.List;


import com.customer.orders.relation.request.order.OrderRequest;

public class CustomerRequest {

	private String customerName;
	private String email;
	private String mobileNumber;
	private String address;
	
	private List<OrderRequest> orders;
	
	public List<OrderRequest> getOrders() {
		return orders;
	}
	public void setOrders(List<OrderRequest> orders) {
		this.orders = orders;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getMobileNumber() {
		return mobileNumber;
	}
	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}

}


