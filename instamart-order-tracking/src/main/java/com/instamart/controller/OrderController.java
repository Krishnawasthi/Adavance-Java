package com.instamart.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.instamart.entity.Order;
import com.instamart.serivce.OrderService; // change to "service" if you rename the package

@Controller
public class OrderController {

	@Autowired
	private OrderService orderService;

	@GetMapping("/")
	public String home() {
		return "redirect:/place-order";
	}

	@GetMapping("/place-order")
	public String showPlaceOrderForm(Model model) {

		model.addAttribute("order", new Order());
		return "place-order";

	}

	@PostMapping("/place-order")
	public String placeOrder(@ModelAttribute("order") Order order, BindingResult bindingResult, Model model) {

		// e.g. quantity left empty or typed as text
		if (bindingResult.hasErrors()) {

			model.addAttribute("errorMessage", " Please enter valid values in all fields.");
			return "place-order";
		}

		try {

			Order savedOrder = orderService.placeOrder(order);

			model.addAttribute("orderId", savedOrder.getOrderId());
			return "order-success";
		} catch (IllegalArgumentException e) {
			model.addAttribute("errorMessage", e.getMessage());
			return "place-order";
		}

	}
	
	  // ---------- Track Order ---------------------------------
	
	@GetMapping("/track-order")
    public String showTrackOrderForm() {
        return "track-order";
    }
  
	  @PostMapping("/track-order")
  public String trackOrder(@RequestParam("orderId") String orderId, Model model) {
		  
		  Order foundOrder = orderService.getOrderById(orderId);
		  if(foundOrder == null) {
			  
			  model.addAttribute("errorMessage", "Order ID not found.");
		  }else {
			  
			  
			  model.addAttribute("order", foundOrder);
		  }
		  return "track-order";
		  
	  }
	  
	  

	
}

