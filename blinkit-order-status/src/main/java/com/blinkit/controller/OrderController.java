package com.blinkit.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class OrderController {
	
	 @GetMapping("/")
	    public String homePage() {
	        return "index";
	    }
	
	@GetMapping("orderStatus")
	@ResponseBody
	public String orderStatus(@RequestParam("orderId") String orderId, Model model){
		
		System.out.println("this is your order and the order id is : "+ orderId);
		return "orderStatus";
		
	}

}
