package com.categoryproduct.relationship.repository.product;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.categoryproduct.relationship.entity.product.ProductEntity;

@Repository
public interface ProductRepository extends CrudRepository<ProductEntity, Long> {
	
}