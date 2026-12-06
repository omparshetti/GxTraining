package com.endava.dec8;

public class ImmutableClas {

	private final int id;
	private final String name;
	private final int age;
	
	public ImmutableClas(int id, String name, int age) {
		super();
		this.id = id;
		this.name = name;
		this.age = age;
	}
	
	public int getId() {
		return id;
	}
	public String getName() {
		return name;
	}
	public int getAge() {
		return age;
	}
}
