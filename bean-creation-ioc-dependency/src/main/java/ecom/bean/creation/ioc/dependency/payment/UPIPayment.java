package ecom.bean.creation.ioc.dependency.payment;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import ecom.bean.creation.ioc.dependency.PaymentService;

@Component
@Qualifier("upi")
public class UPIPayment implements PaymentService {

	@Override
	public void pay() {
		
		System.out.println("<<<<<Pay via UPI>>>>>");
		
	}

}
