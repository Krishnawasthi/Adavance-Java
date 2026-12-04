package com.bigbasket.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "orderTracking")
public class Order {
	
	@Id // primary key 
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	private int orderId;
	
	@Column
	private String customerName;
	private String mobileNumber;
	private String productName;
	private int quantity;
	private String deliveryAddress;
	private LocalDate orderDate;
	private String orderStatus;
}
