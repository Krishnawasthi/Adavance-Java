package com.ecom.shopeasy.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecom.shopeasy.entity.Product;
import com.ecom.shopeasy.request.ProductRequest;
import com.ecom.shopeasy.response.ProductResponse;
import com.ecom.shopeasy.service.ProductService;

@RestController
@RequestMapping("ecom/shopeasy")
public class ProductController {
	
	@Autowired
	ProductService productService;
	
	@PostMapping("products")
	public ProductResponse addProd(@RequestBody  ProductRequest productRequest) {
		
		ProductResponse response = productService.addProduct(productRequest);
		return response;
		
	}
	
	
	@GetMapping("products")
	public Iterable<Product> getAllProd(){
		
		return productService.getAllProduct();
		
	}

}
