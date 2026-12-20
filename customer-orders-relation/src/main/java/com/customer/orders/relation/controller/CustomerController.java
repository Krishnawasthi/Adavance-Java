package com.customer.orders.relation.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.customer.orders.relation.request.customer.CustomerRequest;
import com.customer.orders.relation.service.customer.CustomerService;

@RestController
@RequestMapping("customer")
public class CustomerController {

	@Autowired
	private CustomerService categoryService;

	@PostMapping("create")
	public String createCustomer(@RequestBody CustomerRequest categoryRequest) {

		return categoryService.saveCustomer(categoryRequest);
	}

}
