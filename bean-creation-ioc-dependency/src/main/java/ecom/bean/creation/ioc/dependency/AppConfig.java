package ecom.bean.creation.ioc.dependency;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import ecom.bean.creation.ioc.dependency.payment.CardPayment;
import ecom.bean.creation.ioc.dependency.payment.UPIPayment;
import ecom.bean.creation.ioc.dependency.random.User;

@Configuration

@ComponentScan(basePackages = "ecom.bean.creation.ioc.dependency")
public class AppConfig {
	
	@Bean
	public User createUser() {
		
		return new User("krish", 22);
		
	}
		
	@Bean 
	@Qualifier("card")
	public PaymentService addCardPayment() {
		
		
		return new CardPayment();
	}
	
	@Bean ("UPI")
	
	@Qualifier("upi")
	public PaymentService addUPIPayment() {
		
		
		return new UPIPayment();
	}
    
	
	@Bean 
	public OrderService yourOrderService(@Qualifier("upi") PaymentService paymentService) {
		
		
		return new OrderService(paymentService);
	}

}
