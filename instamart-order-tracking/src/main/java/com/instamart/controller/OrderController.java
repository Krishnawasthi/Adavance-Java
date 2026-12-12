package com.instamart.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class OrderController {
   
	
	@GetMapping("/orderStatus")
	public String orderStatus() {
		System.out.println("OrderController.orderStatus().............");
		return "order status : placed";
	
		
	}
}
