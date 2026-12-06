
// 7  .Write a program to perform operation with super keyword.

package Sep_11;

class AnimalQ7{
	
	private String sound;

	AnimalQ7(String sound){
		this.sound=sound;
	}
	
	void display() {
		System.out.println(sound + " Sounds");
	}
}

class CatQ7 extends AnimalQ7{

	private String colour;

	CatQ7(String Sound, String colour) {
		super(Sound);						// using super to call the parent class 
		this.colour = colour;
	}
	
	void display() {
		super.display();				// using super to call the display method of parent class
		System.out.println("Colour is : " + colour);
	}
	
}

public class question7 {
	
	public static void main(String[] args) {
		AnimalQ7 an = new AnimalQ7("Dog");
		an.display();
		
		CatQ7 c = new CatQ7("Cat","White");
		c.display();
	}
}
