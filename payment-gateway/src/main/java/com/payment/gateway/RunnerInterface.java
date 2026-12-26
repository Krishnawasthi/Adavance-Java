package com.payment.gateway;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component      
public class RunnerInterface implements  ApplicationRunner{

	private PaymentGateway gateway;
	
	
	
	public RunnerInterface(PaymentGateway gateway) {
		super();
		this.gateway = gateway;
	}



	@Override
	public void run(ApplicationArguments args) throws Exception {
		
	//	gateway.print(); 
	}
	

}
