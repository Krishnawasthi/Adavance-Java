package ecom.coding.factory.bean.initialization.lazy;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy
public class OrderService {
  
	private PaymentService paymentService;
	
public OrderService() {
		
		System.out.println("Object created Order");
	}
	
//	public OrderService(PaymentService paymentService) {
//		super();
//		this.paymentService = paymentService;
//	}
//
//
//
//	public void placeOrder() {
////		paymentService.pay();
////		System.out.println("Order Placed");
//	}
	
}
