package ecom.sneakers.order.status.order.service;

import ecom.sneakers.order.status.config.AppConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import ecom.sneakers.order.status.payment.service.PaymentService;

@Component
public class OrderService {
  private PaymentService paymentService;
    
//	public OrderService(PaymentService paymentService) {
//		super();
//		this.paymentService = paymentService;
//	}
   
	@Autowired
	public void setPaymentService(PaymentService paymentService) {
		
		this.paymentService = paymentService;
	}
	
	
	public void orderStatus() {
		 
		
		paymentService.pay();
		System.out.println("Order Placed");
		
		getOrder();
		
		  
	}
	
	public void getOrder() {
		
		System.out.println("Order Recieved");
		
	}
   
}//circular dependency is not good practice during production grade application.
//if it is for learning you can solve it through field injection or setter injection.
//where dependency can inject after bean Object creation that not at the time of bean creation.
//but it is not a good practice the class should be resposible for single resposibility principle
