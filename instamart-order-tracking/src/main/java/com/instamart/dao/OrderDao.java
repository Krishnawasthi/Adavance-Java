package com.instamart.dao;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.instamart.entity.Order;

@Repository
public interface OrderDao extends CrudRepository<Order, String> {
	
	@Query(value = "SELECT order_id FROM ORDERS ORDER BY LENGTH(order_id) DESC, order_id DESC LIMIT 1",
		       nativeQuery = true)
		String findLastOrderId();

}
