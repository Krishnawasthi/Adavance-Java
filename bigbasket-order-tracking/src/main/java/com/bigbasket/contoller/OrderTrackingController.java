
package com.bigbasket.contoller;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.bigbasket.entity.Order;
import com.bigbasket.repository.OrderRepository;

@Controller
public class OrderTrackingController {

    @Autowired
    private OrderRepository orderRepository;

    // Open the Place Order page
    @GetMapping("/")
    public String showOrderForm(Model model) {

        model.addAttribute("order", new Order());

        return "place-order";
    }

    // Save the order
    @PostMapping("/place-order")
    public String placeOrder(@ModelAttribute("order") Order order,
                            Model model) {

        order.setOrderDate(LocalDate.now());
        order.setOrderStatus("PLACED");

        Order savedOrder = orderRepository.save(order);

        model.addAttribute("order", savedOrder);

        return "order-success";
    }
}

