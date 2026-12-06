package Nov_14;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class ConstructorArguments {
	private String name;
	private int age;
	private String address;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getId() {
		return age;
	}
	public void setId(int age) {
		this.age = age;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}

	@Override
	public String toString() {
		return "ConstructorArguments [name=" + name + ", age=" + age + ", address=" + address + "]";
	}
	
	public ConstructorArguments(String name, int age, String address) {
		super();
		this.name = name;
		this.age = age;
		this.address = address;
	}
	
	
	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("ConstructorArgument.xml");
		
//		By index
		ConstructorArguments argument = (ConstructorArguments) context.getBean("constructorBeanByindex");	
		System.out.println(argument.toString());
		
//		 By Name
		ConstructorArguments argument2 = (ConstructorArguments) context.getBean("constructorBeanByName");
		System.out.println(argument2.toString());
		
//		By Type
		ConstructorArguments argument3 = (ConstructorArguments) context.getBean("constructorBeanByType");
		System.out.println(argument3.toString());
		
		// print by using alias
		ConstructorArguments argument4 = (ConstructorArguments) context.getBean("newAge");
		System.out.println(argument4.toString());
	}
	
	
}
