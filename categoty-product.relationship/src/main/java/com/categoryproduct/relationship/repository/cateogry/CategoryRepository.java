package com.categoryproduct.relationship.repository.cateogry;

import org.springframework.data.repository.CrudRepository;

import org.springframework.stereotype.Repository;

import com.categoryproduct.relationship.entity.category.CategoryEntity;
import java.util.List;
@Repository
public interface CategoryRepository  extends  CrudRepository<CategoryEntity, Long>{

	  List<CategoryEntity>  findProduct_CategoryByName(String name);
	    	 
	    	 //writing queries find + table name + column of name then its parameter with its type
	    	 
	     
	
}
