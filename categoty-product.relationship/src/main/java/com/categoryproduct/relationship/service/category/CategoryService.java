package com.categoryproduct.relationship.service.category;

import com.categoryproduct.relationship.controller.category.CategoryController;
import com.categoryproduct.relationship.repository.product.ProductRepository;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.categoryproduct.relationship.entity.category.CategoryEntity;
import com.categoryproduct.relationship.entity.product.ProductEntity;
import com.categoryproduct.relationship.repository.cateogry.CategoryRepository;
import com.categoryproduct.relationship.request.category.CategoryRequest;
import com.categoryproduct.relationship.request.product.ProductRequest;

@Service
public class CategoryService {

	private final CategoryController categoryController;
	private final ProductRepository productRepository;
	@Autowired
	private CategoryRepository categoryRepository;

	CategoryService(ProductRepository productRepository, CategoryController categoryController) {
		this.productRepository = productRepository;
		this.categoryController = categoryController;
	}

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
	public void findCategory(String name) {
		
		  List<CategoryEntity> categories = productRepository.findProduct_CategoryByName(name);
		
		  for(CategoryEntity categoryEntity : categories) {
			  
			  System.out.println(categoryEntity.getId());
			  System.out.println(categoryEntity.getName());
			  
			  
		  }
	}

}
