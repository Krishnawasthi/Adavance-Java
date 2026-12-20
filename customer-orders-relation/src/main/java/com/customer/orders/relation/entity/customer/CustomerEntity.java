package com.customer.orders.relation.entity.customer;

import java.util.List;

import com.customer.orders.relation.entity.order.OrderEntity;


import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "customer")
public class CustomerEntity {

	
		
		@Id
		@GeneratedValue(strategy = GenerationType.IDENTITY) 
	    private Long customerId;
		
		@Column
	    private String customerName;
	    private String email;
	    private String mobileNumber;
	    private String address;
	    
	  
	    
	    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL) //all the operation perform in parent also affect the child
	    private List<OrderEntity> orders;



		public Long getCustomerId() {
			return customerId;
		}



		public void setCustomerId(Long customerId) {
			this.customerId = customerId;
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



		public List<OrderEntity> getOrders() {
			return orders;
		}



		public void setOrders(List<OrderEntity> orders) {
			this.orders = orders;
		}
	    
	    
	    
	}
	

