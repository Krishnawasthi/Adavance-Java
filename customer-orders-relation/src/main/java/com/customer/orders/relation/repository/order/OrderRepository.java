package com.customer.orders.relation.repository.order;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.customer.orders.relation.entity.customer.CustomerEntity;
import com.customer.orders.relation.entity.order.OrderEntity;

@Repository
public interface OrderRepository extends CrudRepository<OrderEntity, Long> {

}
