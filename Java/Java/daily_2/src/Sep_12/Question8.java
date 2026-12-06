package Sep_12;

abstract class Appliance{
	abstract void turnOn();
}

interface EnergyEfficient{
	void energyRating();
}

// concrete class Washing Machine
class washingMachine extends Appliance implements EnergyEfficient{

	@Override
	void turnOn() {
		System.out.println("Washing Machine is turning on");
	}
	
	@Override
	public void energyRating() {
		System.out.println("Rating of Washing Machine is 9.5");
	}
}

public class Question8 {

	public static void main(String[] args) {
	
		Appliance machineOne = new washingMachine();
		EnergyEfficient machineTwo = new washingMachine();
		
		machineOne.turnOn();
		machineTwo.energyRating();

	}

}
