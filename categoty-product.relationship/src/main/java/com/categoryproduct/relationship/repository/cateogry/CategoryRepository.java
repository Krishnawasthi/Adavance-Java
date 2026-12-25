package com.categoryproduct.relationship.repository.cateogry;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

import org.springframework.stereotype.Repository;

import com.categoryproduct.relationship.entity.category.CategoryEntity;


import java.util.List;
@Repository
public interface CategoryRepository  extends  JpaRepository<CategoryEntity, Long>{

	  List<CategoryEntity>  findProduct_CategoryByName(String name);
	    	 
	    	 //writing queries find + table name + column of name then its parameter with its type
	    	 Page<CategoryEntity> findByName(String name, Pageable pageable);
	     
	
}
