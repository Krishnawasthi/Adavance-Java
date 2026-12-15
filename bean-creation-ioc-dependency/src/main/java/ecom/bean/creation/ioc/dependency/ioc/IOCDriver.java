package ecom.bean.creation.ioc.dependency.ioc;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import ecom.bean.creation.ioc.dependency.AppConfig;
import ecom.bean.creation.ioc.dependency.OrderService;
import ecom.bean.creation.ioc.dependency.PaymentService;

public class IOCDriver {

	public static void main(String args[]) {
		
		ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
		
		OrderService order = context.getBean(OrderService.class);
		
		order.OrderStatus();
		
		
	
	}
	
}
