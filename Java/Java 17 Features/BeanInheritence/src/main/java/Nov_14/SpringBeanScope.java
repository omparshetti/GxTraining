package Nov_14;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class SpringBeanScope {

	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("SpringBeanScope.xml");
		
		SpringBeanScope scope = (SpringBeanScope) context.getBean("firstBean");
		System.out.println(scope.toString().hashCode());
		
		SpringBeanScope scope2 = (SpringBeanScope) context.getBean("firstBean");
		System.out.println(scope2.toString().hashCode());
		
	}
}
