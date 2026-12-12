package com.instamart.dao;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.instamart.entity.Order;

@Repository
public interface OrderDao extends CrudRepository<Order, String> {

}
