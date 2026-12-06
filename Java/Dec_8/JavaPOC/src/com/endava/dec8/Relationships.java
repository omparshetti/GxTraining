package com.endava.dec8;

class Engine {
	private int engNo;
	private String type;
	private String model;

	public Engine(int engNo, String type, String model) {
		this.engNo = engNo;
		this.type = type;
		this.model = model;
	}
	
	public int getEngNo() {
		return engNo;
	}

	public void setEngNo(int engNo) {
		this.engNo = engNo;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getModel() {
		return model;
	}

	public void setModel(String model) {
		this.model = model;
	}

	void start() {
		System.out.println("Engine Started");
	}

	@Override
	public String toString() {
		return "Engine [engNo=" + engNo + ", type=" + type + ", model=" + model + "]";
	}

}

class Car {
	private String name;
	private Engine engine;

	public Car(String name, Engine engine) {
		super();
		this.name = name;
		this.engine = engine;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Engine getEngine() {
		return engine;
	}

	public void setEngine(Engine engine) {
		this.engine = engine;
	}

	@Override
	public String toString() {
		return "Car [name=" + name + ", engine=" + engine + "]";
	}
	
	void startCar() {
		System.out.println(name + " is Starting...");
		engine.start();
		System.out.println(engine.toString());
	}
}

public class Relationships {
	public static void main(String[] args) {
		Engine engine = new Engine(1, "petrol", "PET100");
		Car car = new Car("Rolls Royce", engine);
		
		car.startCar();

	}
}
