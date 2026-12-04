package com.bigbasket.contoller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.bigbasket.request.OrderRequest;
import com.bigbasket.reponse.OrderResponse;
import com.bigbasket.service.OrderService;

@Controller
public class OrderTrackingController {

    @Autowired
    private OrderService orderService;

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
}