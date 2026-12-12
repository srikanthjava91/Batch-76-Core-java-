package com.oops.abstraction;

public class Car extends Vehicle {

	Car(){
		System.out.println("no arg constructor called From Car");
	}
	
	Car(String brand) {
		super(brand);
	}
//
	@Override
	void move() {
		System.out.println("Car is moving on four wheels");
	}

	@Override
	public void navigate(String location) {
		System.out.println("Navigating to " + location);
	}

	@Override
	public void getCurrentLocation() {
		System.out.println("Current location: Hyderabad");
	}

	@Override
	public void calculateDistance(String source, String destination) {
		System.out.println("Calculating distance from " + source + " to " + destination);
	}

	@Override
	void hi() {
		// TODO Auto-generated method stub
		
	}

}
