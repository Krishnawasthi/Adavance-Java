package com.bigbasket.repository;

import org.springframework.data.repository.CrudRepository;

import com.bigbasket.entity.Order;

public interface OrderRepository extends CrudRepository<Order, Integer> {
	

}
