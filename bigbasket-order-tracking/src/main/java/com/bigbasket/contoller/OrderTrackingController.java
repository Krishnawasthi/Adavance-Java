package com.bigbasket.contoller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.bigbasket.request.OrderRequest;
import com.bigbasket.entity.Order;
import com.bigbasket.reponse.OrderResponse;
import com.bigbasket.repository.OrderRepository;
import com.bigbasket.service.OrderService;

@Controller
public class OrderTrackingController {

    @Autowired
    private OrderService orderService;
    @Autowired
    private OrderRepository orderRepository;
    
    @GetMapping("/")
    public String showOrderForm(Model model) {
        model.addAttribute("orderRequest", new OrderRequest());
        return "place-order";
    }

    @PostMapping("/place-order")
    public String placeOrder(
            @ModelAttribute("orderRequest") OrderRequest orderRequest,
            Model model) {

        OrderResponse response = orderService.doRideBooking(orderRequest);
        model.addAttribute("response", response);

        return "order-success";
    }
    
    @GetMapping("/track-order")
    public String showTrackOrder() {
        return "track-order";
    }

    @PostMapping("/track-order")
    public String trackOrder(
            @RequestParam("orderId") int orderId,
            Model model) {

        Optional<Order> result = orderRepository.findById(orderId);

        if (result.isPresent()) {
            model.addAttribute("order", result.get());
        } else {
            model.addAttribute("message", "Order ID not found.");
        }

        return "track-order";
    }
}