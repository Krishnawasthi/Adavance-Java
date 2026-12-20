package ecom.bena.full.life.cycle;

import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App 
{
    public static void main( String[] args )
    {
    ConfigurableApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
      	
      //UserService user = context.getBean(UserService.class);
      	
     CartService cart = context.getBean(CartService.class);
      
     
     System.out.println(cart.getValue(1));
     System.out.println(cart.getValue(2));
     System.out.println(cart.getValue(3));
     System.out.println(cart.getValue(4));
     
     context.close();
    }
}
