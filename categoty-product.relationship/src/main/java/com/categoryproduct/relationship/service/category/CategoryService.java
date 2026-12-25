package com.categoryproduct.relationship.service.category;

import com.categoryproduct.relationship.controller.category.CategoryController;
import com.categoryproduct.relationship.repository.product.ProductRepository;


import java.util.ArrayList;
import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.categoryproduct.relationship.entity.category.CategoryEntity;
import com.categoryproduct.relationship.entity.product.ProductEntity;
import com.categoryproduct.relationship.execption.CategoryNotFound;
import com.categoryproduct.relationship.repository.cateogry.CategoryRepository;
import com.categoryproduct.relationship.request.category.CategoryRequest;
import com.categoryproduct.relationship.request.product.ProductRequest;

@Service
public class CategoryService {

	
	@Autowired
	private CategoryRepository categoryRepository;

	

	public String saveCategory(CategoryRequest categoryRequest) {

		CategoryEntity categoryEntity = new CategoryEntity();

		// getting the request from user from category request and setting the value in
		// entity and saving to database
		categoryEntity.setName(categoryRequest.getName());
		categoryEntity.setStatus(categoryRequest.getStatus());
		categoryEntity.setCat_desc(categoryRequest.getCat_desc());
      
		List<ProductRequest> products = categoryRequest.getProducts();

		// creating a list to adding the product and its details
		List<ProductEntity> productForEntity = new ArrayList<ProductEntity>();

		for (ProductRequest productReq : products) {
			ProductEntity prodEntity = new ProductEntity();

			prodEntity.setName(productReq.getName());
			prodEntity.setProd_desc(productReq.getProd_desc());
			prodEntity.setPrice(productReq.getPrice());
			prodEntity.setQuantity(productReq.getQuantity());
			prodEntity.setStatus(productReq.getStatus());
          
			prodEntity.setCategory(categoryEntity);
			
			productForEntity.add(prodEntity);

		}

		categoryEntity.setProducts(productForEntity);

		CategoryEntity response = categoryRepository.save(categoryEntity);
		String message = null;
		if (response.getId() > 0) {

			message = "category created for " + response.getProducts().size() + " product and category is "
					+ response.getId();

			System.out.println(message);
		}
    return message;   
    
	}
	//custom derived method which have some rules to convert this into query
	public String  findCategory(String name) {
		
		  List<CategoryEntity> categories = categoryRepository.findProduct_CategoryByName(name);
		   int totolCategies = 0;
		  for(CategoryEntity categoryEntity : categories) {
			  
			  System.out.println(categoryEntity.getId());
			  System.out.println(categoryEntity.getName());
			  
			  totolCategies++;
		  }
			  if(totolCategies == 0) {
				  
				  throw new CategoryNotFound(" Category not found : "+name);
				  
			  }
		  
		  return "found total categories: " +   totolCategies;
		  
		  
	}
	
	
  //pagiing-----------------------------------pagination--------------------------------
	
	public String findCategoreis(int pageNumber, int pageSize) {
		
	Pageable pageable =	PageRequest.of( pageNumber,  pageSize);
		   
	Page<CategoryEntity> result = 	categoryRepository.findAll( pageable);
		
	for(CategoryEntity categoryEntity : result) {
		
		
		System.out.println("category Id: "+ categoryEntity.getId()+" " + " category name:  "+  categoryEntity.getName()+ " " + "status: "+  categoryEntity.getStatus() );
	}
		return "response";
				
	}
	
	public Page<CategoryEntity> getCategory(String name, int page , int size) {
		
		
		Pageable pageable = PageRequest.of(page, size);
		return categoryRepository.findByName(name, pageable);
	}
}
