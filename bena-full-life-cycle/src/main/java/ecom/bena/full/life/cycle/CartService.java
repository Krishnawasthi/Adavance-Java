package ecom.bena.full.life.cycle;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.BeanNameAware;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component
public class CartService implements BeanNameAware, ApplicationContextAware /* implements InitializingBean8 */ {

	Map<Integer, String> mp;

	public CartService() {

		mp = new HashMap<>();
		System.out.println("Cart service contructor called");

	}
 //-------------------------post construct method for initialized bean ready for the operation  
	//there can be operation like clear cache, loading also data , retrieving data
 
	@PostConstruct
	public void start2() {

		System.out.println("bean is ready to use");
		mp.put(1, "iphone 18");
		mp.put(2, "realme");
		mp.put(3, "one plus");
		mp.put(4, "huewaie");

	}
  //method for business logic for cart service 
	public void addToCart() {

		System.out.println("Added to Cart");
	}

	//getting value from the map 
	public String getValue(int key) {

		return mp.get(key);

	}
	@Override
	public void setBeanName(String name) {
		
		System.out.println("bean name is : "+ name);
		
	}

	@Override
	public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {

        System.out.println("the name of Application context container "+ applicationContext.getClass());
		
	}
	
	//------------------destroying-- with--pre construct--------------------------------------//
	
	@PreDestroy
	public void destroywithContruct() {
		System.out.println("bean is getting destroyed.....");
		
		mp.clear();
	}
	
	
//	@Override
//	public void destroy() throws Exception {
//		System.out.println("bean is getting destroyed");
//		mp.clear();
//	}

//-----------------------------------init destroy method---------------------------------
//	public void destroy1() {
//		
//		
//		System.out.println("bean is getting destroyed BY init method");
//          mp.clear();
//	}
	
	
	
	//--------------------------------initializing bean throw initializing interface -----------------------------//
//	@Override
//	public void afterPropertiesSet() throws Exception {
//		
//		System.out.println("bean is ready to use");
//		mp.put(1, "iphone 18");
//		mp.put(2, "realme");
//		mp.put(3, "one plus");
//		mp.put(4, "huwaie");
//		
//	}

	//------------------------initializing through ---------init method by creating bean in AppConfig-----------------------//
//	public void start() {
//
//		System.out.println("bean is ready to use");
//		mp.put(1, "iphone 18");
//		mp.put(2, "realme");
//		mp.put(3, "one plus");
//		mp.put(4, "huewaie");
//
//	}


}
