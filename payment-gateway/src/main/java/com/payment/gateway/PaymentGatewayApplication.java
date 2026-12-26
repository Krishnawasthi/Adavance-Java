package com.payment.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class PaymentGatewayApplication {

	public static void main(String[] args) {
		ApplicationContext context  = SpringApplication.run(PaymentGatewayApplication.class, args);
		
	        PaymentGateway gateway 	= context.getBean(PaymentGateway.class);
	        
	        System.out.println(gateway.getType());
	        System.out.println(gateway.getRetryCount());
	        System.out.println(gateway.getTimeOut());
	       
    
	}

}
