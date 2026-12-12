package com.collectionsframework;

public class Laptop {

	String brand;
	String model;
	double price;
	int ram;

	@Override
	public String toString() {
		return "Laptop [brand=" + brand + ", model=" + model + ", price=" + price + ", ram=" + ram + "]";
	}

	public Laptop(String brand, String model, double price, int ram) {
		super();
		this.brand = brand;
		this.model = model;
		this.price = price;
		this.ram = ram;
	}

}
