package ecom.balenciaga.jeans.order.beans.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import ecom.balenciaga.jeans.order.beans.order.OrderService;

@Configuration
@ComponentScan("ecom.balenciaga.jeans.order.beans")
public class AppConfig {

	@Bean
	public OrderService getOrder() {
		
		return  new  OrderService();
		
	}
	

	@Bean
	public OrderService getOrder2() {
		
		return  new  OrderService();
		
	}
	
	@Bean
	public OrderService getOrder3() {
		
		return  new  OrderService();
		
	}
}
