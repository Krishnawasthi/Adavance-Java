package ecom.sneakers.order.status;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import ecom.sneakers.order.status.config.AppConfig;
import ecom.sneakers.order.status.order.service.OrderService;

public class App 
{
    public static void main( String[] args )
    {
      
    	ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
    	
    	    OrderService order =    context.getBean(OrderService.class);

    	    order.orderStatus();
    }
}
