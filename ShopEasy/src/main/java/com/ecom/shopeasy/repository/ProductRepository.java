package com.ecom.shopeasy.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.ecom.shopeasy.entity.Product;

@Repository
public interface ProductRepository extends CrudRepository<Product, Integer> {
	

}
