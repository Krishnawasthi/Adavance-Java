package ecom.bean.creation.ioc.dependency;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class OrderService {
	
	
	PaymentService paymentService;
  
	@Autowired
	public OrderService(@Qualifier("upi") PaymentService paymentService) {
		super();
		this.paymentService = paymentService;
	}

	public void OrderStatus() {
	    paymentService.pay();
		System.out.println("Order Status:  Placed");
	}
}
