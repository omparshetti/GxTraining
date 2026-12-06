package Sep_12;

abstract class Vehicle {
	abstract void start();

	// concrete method
	public static void stop() {
		System.out.println("Vehicle Stops <-- Concrete Class");
	}
}

class Car extends Vehicle {

	@Override
	void start() {
		System.out.println("Car Starts");
	}

}

class Bike extends Vehicle {

	@Override
	void start() {
		System.out.println("Bike Starts");
	}

}

public class Question7 {
	public static void main(String[] args) {
		Vehicle car = new Car();
		Vehicle bike = new Bike();
		
		car.start();
		car.stop();
		
		bike.start();
		bike.stop();
	}
}
