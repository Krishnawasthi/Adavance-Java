package com.ecom.shopeasy.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecom.shopeasy.entity.Product;
import com.ecom.shopeasy.repository.ProductRepository;
import com.ecom.shopeasy.request.ProductRequest;
import com.ecom.shopeasy.response.ProductResponse;

@Service
public class ProductService {
	
	@Autowired
	ProductRepository productRepository;
	
	public ProductResponse addProduct(ProductRequest productRequest) {
		
		Product product = new Product();
		ProductResponse productResponse = new ProductResponse();
		
		product.setName(productRequest.getName());
		product.setDescription(productRequest.getDescription());
		product.setPrice(productRequest.getPrice());
		product.setStockQuantity(productRequest.getStockQuantity());
		
	   Product response = productRepository.save(product);
		
	  
	   
		if(product.getProductId() > 0) {
			
			productResponse.setMessage("Product added successfully to ShopEasy.");

			productResponse.setResponseCode(201);

			productResponse.setProductId(product.getProductId());

			productResponse.setProductName(product.getName());
			
		}
		
		
		return productResponse;
		
	}
	
      
}
