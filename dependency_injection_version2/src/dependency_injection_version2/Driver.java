package dependency_injection_version2;

public class Driver {

	public static void main(String[] args) {
		
		
		Notification notification = new POPUpNotification();
		
	
		OrderService order = new OrderService();
		
		order.setNotification(notification);
	        order.placeOrder();
	     
		 
	}
}

//we are setting the dependency from outside show class  is responsible for its own responsibilities.
//class don't need to create it just need to ask.
// that describe the loose coupling.
