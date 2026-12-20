package ecom.bena.full.life.cycle;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class OrderService {
      
	
	private PaymentService paymentService ;
	
	
	@Autowired
	public OrderService(PaymentService paymentService) {

		this.paymentService = paymentService;
	}



	public void orderStatus() {
		System.out.println("Order placed");
		
		

	}
}
