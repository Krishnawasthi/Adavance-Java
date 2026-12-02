package com.zepto.ordercontroller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.zepto.orderservice.OrderService;

@Controller
public class OrderController {
	
	@GetMapping("orderStatus")
	
	public String orderStatus(@RequestParam ("orderID") String orderID, Model model) {
		
		
		
		OrderService orderSerRespone = new  OrderService();
		
		 orderSerRespone.setMessage("Your item has delivered on time");
		 orderSerRespone.setOrderID(orderID);
		 orderSerRespone.setOrderName("Iphone 17 pro max");
		 orderSerRespone.setOrderNumber(orderID);
		 orderSerRespone.setOrderStatus("Delivered");
		 orderSerRespone.setPaymentStatus("Paid");
		
		model.addAttribute("orderResponse", orderSerRespone);
		
		return "orderStatus";
	
		
		
	}
	
	

}
