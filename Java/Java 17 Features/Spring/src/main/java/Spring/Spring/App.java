package Spring.Spring;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
	public static void main(String[] args){
		System.out.println("Hello World!");
		
		ApplicationContext context = new ClassPathXmlApplicationContext("file:src/main/java/config.xml");
//		ApplicationContext context2 = new ClassPathXmlApplicationContext("config.xml");
		
		Student student = (Student) context.getBean("student1");
		System.out.println(student);
		
//		Student student2 = (Student) context2.getBean("student1");
//		System.out.println(student2);
	}
}
