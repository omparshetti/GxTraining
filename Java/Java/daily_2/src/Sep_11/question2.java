
// 2.	Write a Java program for Method overriding and Method overloading

package Sep_11;

// Classes of method overloading
class AddQ1{
	public int add(int a, int b) {
		return a+b;
	}
	
	public int add(int a, int b, int c) {
		return a+b+c;
	}
}


// classes of method overriding

class Animal{
	void Sounds(){
		System.out.println("Animal Sounds");
	}
}

class Cat extends Animal{
	void Sounds() {
		System.out.println("Cat Mewos");
	}
}

public class question2 {

	public static void main(String[] args) {
		
		// method overloading
		AddQ1 obj = new AddQ1();
		System.out.println(obj.add(2, 5));
		System.out.println(obj.add(2, 5, 7));
		
		// method overriding
		Animal a = new Animal();
		Cat c = new Cat();
		a.Sounds();
		c.Sounds();
		
		Animal ac = new Cat();
		ac.Sounds();
		
		
	}

}