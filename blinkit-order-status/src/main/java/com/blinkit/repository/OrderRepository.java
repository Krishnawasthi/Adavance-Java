package com.blinkit.repository;

import java.util.HashMap;
import java.util.Map;

import com.blinkit.model.Order;

public class OrderRepository {
	
	
  private final Map<String , Order> orders = new HashMap<>();
  
  
  //1. saving order into the database
  public void save(Order order) {
	  
	  
  }
  
  //2. Searching the perticular item by its id 
  public Order findById(String OrderId) {
	  
	  
	return null;
	  
	  
  }
  
  //3. checking the order exit in the repo or not 
  
  public boolean existById(String orderId) {
	  
	  return false;
  }
  //4. deleting the item by its id  
  public void deleteId(String orderId) {
	  
	  
  }
  
}
