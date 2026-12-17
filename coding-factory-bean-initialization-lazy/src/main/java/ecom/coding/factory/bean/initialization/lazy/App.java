package ecom.coding.factory.bean.initialization.lazy;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App 
{
    public static void main( String[] args )
    {
      ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
      
    //  OrderService  order =   context.getBean(OrderService.class);
      
       PaymentService pay = context.getBean(PaymentService.class);
    }
}
