package com.bigbasket.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;

@Entity
public class Order {
	
	private int orderId;
	private String customerName;
	private String mobileNumber;
	private String productName;
	private int quantity;
	private String deliveryAddress;
	private LocalDate orderDate;
	private String orderStatus;
}
