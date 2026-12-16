package ecom.bean.creation.ioc.dependency.payment;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import ecom.bean.creation.ioc.dependency.PaymentService;


@Component
@Primary
//@Qualifier("cardPayment")
public class CardPayment implements PaymentService {

	@Override
	public void pay() {
		
		System.out.println(" Pay via Card ");
		
	}

	
	
}
