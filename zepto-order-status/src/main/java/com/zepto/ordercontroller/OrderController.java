package com.zepto.ordercontroller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.zepto.orderservice.OrderService;
import com.zepto.response.OrderResponse;

@Controller
public class OrderController {
	
	
	 @Autowired
	OrderService orderService;
	 
	 
	 
	@GetMapping("orderStatus")
	public String orderStatus(@RequestParam ("orderID") String orderID, Model model) {
		System.out.println(" Received request for order : " + orderID);
		OrderResponse orderResponse = orderService.getOrderStatus(orderID);
		
		model.addAttribute("orderResponse", orderResponse);
		
		return "orderStatus";
	
		
		
	}
	
	

}
