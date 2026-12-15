package com.blinkit.model;

import java.util.List;

public class Order {
	private String orderId;
	private String customerName;
	private List<OrderItem> orderItems;
	private double totalAmount;
	
	public String getOrderId() {
		return orderId;
	}


	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}


	public String getCustomerName() {
		return customerName;
	}


	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}


	public List<OrderItem> getOrderItems() {
		return orderItems;
	}


	public void setOrderItems(List<OrderItem> orderItems) {
		this.orderItems = orderItems;
	}


	public double getTotalAmount() {
		return totalAmount;
	}


	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}


	public String getOrderStatus() {
		return orderStatus;
	}


	public void setOrderStatus(String orderStatus) {
		this.orderStatus = orderStatus;
	}


	public String getPaymentStatus() {
		return paymentStatus;
	}


	public void setPaymentStatus(String paymentStatus) {
		this.paymentStatus = paymentStatus;
	}


	private String orderStatus;
	private String paymentStatus;
	
	
	public Order(String orderId, String customerName, List<OrderItem> orderItems, double totalAmount,
			String orderStatus, String paymentStatus) {
		super();
		this.orderId = orderId;
		this.customerName = customerName;
		this.orderItems = orderItems;
		this.totalAmount = totalAmount;
		this.orderStatus = orderStatus;
		this.paymentStatus = paymentStatus;
	}
	
}
