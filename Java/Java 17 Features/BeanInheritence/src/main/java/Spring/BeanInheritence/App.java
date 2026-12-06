package Spring.BeanInheritence;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import AnimeSeries.AnimeSeries;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
       
    	ApplicationContext context = new ClassPathXmlApplicationContext("application-context.xml");
    	AnimeSeries anime = (AnimeSeries) context.getBean("childBean");
    	
    	System.out.println(anime.toString());
    }
}
