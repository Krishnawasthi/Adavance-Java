package dependency_injection_version2;

public class OrderService {
  
	Notification notification;


	public void setNotification(Notification notification) {
		this.notification = notification;
	}


	public void placeOrder() {
 		
 		System.out.println("your order has been placed..");
 		notification.sentNotification();

	}
}
