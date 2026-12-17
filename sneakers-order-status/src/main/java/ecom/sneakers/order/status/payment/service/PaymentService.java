package ecom.sneakers.order.status.payment.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import ecom.sneakers.order.status.order.service.OrderService;

@Component
public class PaymentService {
	
	
	private OrderService orderService;
	
	
//	public PaymentService(OrderService orderService) {
//		super();
//		this.orderService = orderService;
//	}


	public void pay() {
		
		System.out.println("Payment Done");
		
	
	}

}
