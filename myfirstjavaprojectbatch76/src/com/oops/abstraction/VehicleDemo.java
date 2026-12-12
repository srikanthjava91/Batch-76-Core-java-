package com.oops.abstraction;

public class VehicleDemo {

	public static void main(String[] args) {
		System.out.println("main method started !!");

		// Cannot instantiate the type Vehicle
//		Vehicle v1 = new Vehicle();
		
//		List<Integer> l = new ArrayList<>();

		// child Object & Child Reference we can execute both parent & Child
		Vehicle c = new Car();
		c.calculateDistance("HYD", "VJD");
		c.move();
		c.findNearbyPlaces(null);

		GPS b = new Bike();
		b.calculateDistance("Banglore", "HYd");
//		b.move();

	}

}
