package ecom.balenciaga.jeans.order.beans;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import ecom.balenciaga.jeans.order.beans.config.AppConfig;
import ecom.balenciaga.jeans.order.beans.order.OrderService;

public class App 
{
    public static void main( String[] args )
    {
       ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
       
        OrderService order = context.getBean(OrderService.class);
        OrderService order2 = context.getBean(OrderService.class);
        order.orderStatus();
    
     
    }
}
