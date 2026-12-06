package Sep_12;


interface Flyable {
	void Fly();
}

interface Drivable {
	void Drive();
}

class FlyingCar implements Flyable, Drivable {
	
	@Override
	public void Fly() {
		System.out.println("This car can Fly");
	}
	
	@Override
	public void Drive() {
		System.out.println("This car can Drive");
	}
	
}

public class Question3 {

	public static void main(String[] args) {
		Flyable fly = new FlyingCar();
		Drivable drive = new FlyingCar();
		
		fly.Fly();
		drive.Drive();
	}
}
