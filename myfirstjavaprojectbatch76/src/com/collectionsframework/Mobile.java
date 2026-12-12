package com.collectionsframework;

public class Mobile implements Comparable<Mobile> {

	String brand;
	String model;
	double price;

	@Override
	public String toString() {
		return "Mobile [brand=" + brand + ", model=" + model + ", price=" + price + "]";
	}

	public Mobile(String brand, String model, double price) {
		super();
		this.brand = brand;
		this.model = model;
		this.price = price;
	}

	////Compares this object with the specified object for order. 

	///Returns a negative integer (-1) --> this object is less than the specified object.
	////Returns a zero (0)--> this object is equal to the specified object.
	////Returns a positive integer (1)--> this object is greater than the specified object.

	@Override
	public int compareTo(Mobile o) {
//		if (this.price < o.price) {
//			return -1;
//		} else if (this.price > o.price) {
//			return 1;
//		} else {
//			return 0;
//		}

		return -this.brand.compareTo(o.brand);
	}

}
