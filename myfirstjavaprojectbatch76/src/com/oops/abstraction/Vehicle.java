package com.oops.abstraction;

public abstract class Vehicle implements GPS {

	abstract void hi();

	// no-arg constructor
	Vehicle() {
		System.out.println("no-arg constructor called from Vehicle");
	}

	// Constructor
	public Vehicle(String brand) {
		System.out.println("one arg Constructor called ");
	}

	// instance method
	void move() {
		System.out.println("Move Method called ");
	}

	// static method
	static void welcome() {
		System.out.println("sttaic welcome Method called ");
	}

	@Override
	public void navigate(String location) {
		// TODO Auto-generated method stub

	}

	@Override
	public void getCurrentLocation() {
		// TODO Auto-generated method stub

	}

	@Override
	public void calculateDistance(String source, String destination) {
		// TODO Auto-generated method stub

	}

	@Override
	public void findNearbyPlaces(String location) {
		// TODO Auto-generated method stub

	}

	@Override
	public void estimateArrivalTime(int distance) {
		// TODO Auto-generated method stub

	}
}
