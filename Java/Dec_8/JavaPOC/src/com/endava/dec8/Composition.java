package com.endava.dec8;

class EngineComposition {
	String model;

	EngineComposition(String model) {
		this.model = model;
	}

	void start() {
		System.out.println("Engine " + model + " is starting...");
	}
}

class CarComposition {
	EngineComposition engine;

	CarComposition(String engineModel) {
		engine = new EngineComposition(engineModel);
	}

	void startCar() {
		System.out.println("Starting the car...");
		engine.start();
	}
}

public class Composition {
	public static void main(String[] args) {

		CarComposition car = new CarComposition("V11");
		car.startCar();

	}
}
