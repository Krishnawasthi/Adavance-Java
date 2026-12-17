package ecom.balenciaga.jeans.order.beans.order;

import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;


@Scope("singleton")
public class OrderService {
	
	String name;
	public OrderService() {
		
		System.out.println("Object created ");
	}
	
	public void orderStatus() {
	  
	  System.out.println("Order placed");
  }
	
  
}
