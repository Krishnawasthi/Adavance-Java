package ecom.bena.full.life.cycle;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.BeanNameAware;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

//@Component("userBean")
public class UserService implements BeanNameAware, ApplicationContextAware {

	

	public UserService() {
		System.out.println("User service constructor called ");
		
		
	}

	@Override
	public void setBeanName(String name) {
		
		System.out.println("bean name is : "+ name);
		
	}

	@Override
	public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {

        System.out.println(" the name of Application context container "+ applicationContext);
		
	}

	
	
}
