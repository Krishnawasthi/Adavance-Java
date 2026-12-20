package ecom.bena.full.life.cycle;

import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
public class PaymentService {
 
	public void pay() {
	
		System.out.println("payment done ");
	}

	
	
}
