package ecom.coding.factory.bean.initialization.lazy;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy
public class PaymentService {

	public PaymentService() {
		
		System.out.println("Object created Payment");
	}
	
	
	
//	public void pay() {
//		
//		System.out.println("Payment done");
//	}

}
