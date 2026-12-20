package ecom.bena.full.life.cycle;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan
public class AppConfig {
//------------------------------init method for initializing a bean
//	@Bean(initMethod = "start")
//     public CartService getCartBean() {
//    	 
//    	 return new CartService();
//    	
	
	//-----------------------------init method for destroying a bean
//	@Bean(initMethod = "destroy1")
//	public CartService getCartBean1() {
//   	 
//      	 return new CartService();
//     
//	}

}
